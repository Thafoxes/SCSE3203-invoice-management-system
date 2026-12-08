import { api, invoiceId, openInvoiceResult } from "./invoice-api.js";

const element = (id) => document.getElementById(id);
const displayDate = new Intl.DateTimeFormat("en-MY", { dateStyle: "medium", timeZone: "UTC" });

function showMessage(node, message) {
    node.textContent = message || "";
    node.hidden = !message;
}

function currencyFormatter(currency) {
    return new Intl.NumberFormat("en-MY", { style: "currency", currency }).format;
}

function newRequestId() {
    if (crypto.randomUUID) return crypto.randomUUID();
    const bytes = crypto.getRandomValues(new Uint8Array(16));
    bytes[6] = (bytes[6] & 15) | 64;
    bytes[8] = (bytes[8] & 63) | 128;
    const hex = Array.from(bytes, (byte) => byte.toString(16).padStart(2, "0")).join("");
    return [hex.slice(0, 8), hex.slice(8, 12), hex.slice(12, 16), hex.slice(16, 20), hex.slice(20)].join("-");
}

// Calculate in cents and round tax once per line.
function lineAmounts(quantity, unitPrice, taxRate) {
    const subtotal = quantity * Math.round(unitPrice * 100);
    const rate = Math.round(taxRate * 100);
    const tax = Number((BigInt(subtotal) * BigInt(rate) + 5000n) / 10000n);
    return { subtotal, tax };
}

function setButtonPending(button, pendingLabel) {
    button.dataset.label = button.textContent;
    button.textContent = pendingLabel;
    button.classList.add("is-pending");
}

function clearButtonPending(button) {
    button.textContent = button.dataset.label;
    button.classList.remove("is-pending");
    delete button.dataset.label;
}

async function setupForm(form) {
    const fields = element("invoice-fields");
    const customer = element("customer");
    const dueDate = element("due-date");
    const items = element("items");
    const addButton = element("add-item");
    const error = element("form-error");
    const send = element("send");
    const termButtons = [...element("due-terms").querySelectorAll("button")];
    const undoStrip = element("undo-strip");
    const undoButton = element("undo-remove");
    const formFields = new Map([["customerId", customer], ["dueDate", dueDate]]);
    let busy = false;
    // Keep the removed row and its position so Undo restores the original inputs.
    let removedItem;
    let requestId;
    let options;
    try {
        options = await api("/form");
        // Reuse this ID if the same form is submitted again after a failed request.
        requestId = newRequestId();
    } catch (failure) {
        showMessage(error, failure.form || "Unable to load the invoice form. Reload the page to try again.");
        return;
    }

    for (const option of options.customers) customer.add(new Option(option.name, option.id));
    dueDate.min = options.issueDate;
    dueDate.value = options.issueDate;
    const catalog = new Map(options.catalog.map((item) => [String(item.id), item]));
    const formatMoney = currencyFormatter(options.currency);
    const dueTerms = new Map(termButtons.map((button) => {
        const date = new Date(options.issueDate);
        date.setUTCDate(date.getUTCDate() + Number(button.dataset.dueDays));
        return [button, date.toISOString().slice(0, 10)];
    }));

    function updatePreviewDetails() {
        element("preview-customer").textContent = customer.value ? customer.selectedOptions[0].text : "—";
        element("preview-date").textContent = dueDate.value ? displayDate.format(new Date(dueDate.value)) : "—";
        for (const [button, date] of dueTerms) {
            button.setAttribute("aria-pressed", String(dueDate.value === date));
        }
    }

    function refreshRows() {
        const rows = Array.from(items.children);
        rows.forEach((row, index) => {
            const number = index + 1;
            row.querySelector("legend").textContent = "Item " + number;
            row.querySelector("[data-item-title]").textContent = "Item " + number;
            const remove = row.querySelector("[data-remove]");
            remove.hidden = rows.length === 1;
            remove.setAttribute("aria-label", "Remove item " + number);
            for (const input of row.querySelectorAll("[data-key]")) {
                const errorId = "item-" + number + "-" + input.dataset.key + "-error";
                input.setAttribute("aria-describedby", errorId);
                input.parentElement.querySelector(".field-error").id = errorId;
            }
        });
        const atLimit = rows.length >= 50;
        addButton.disabled = atLimit;
        undoButton.disabled = atLimit;
        element("item-count").textContent = rows.length;
        element("item-count").hidden = rows.length === 0;
        renderTotals();
    }

    function addItem(focus) {
        const row = element("item-template").content.firstElementChild.cloneNode(true);
        const select = row.querySelector("select");
        for (const [id, option] of catalog) select.add(new Option(option.name, id));
        select.addEventListener("change", () => {
            const selected = catalog.get(select.value);
            row.querySelector('[data-key="unitPrice"]').value = selected?.unitPrice ?? "";
            row.querySelector('[data-key="taxRate"]').value = selected?.taxRate ?? "";
            renderTotals();
        });
        row.querySelector("[data-remove]").addEventListener("click", () => {
            const next = row.nextElementSibling || row.previousElementSibling;
            const index = [...items.children].indexOf(row);
            removedItem = { row, index };
            row.remove();
            clearErrors();
            refreshRows();
            undoStrip.hidden = false;
            element("undo-message").textContent = "Item " + (index + 1) + " removed.";
            (next?.querySelector("select") || addButton).focus();
        });
        if (focus) row.classList.add("line-item-enter");
        items.append(row);
        refreshRows();
        if (focus) select.focus();
    }

    function renderTotals() {
        let subtotal = 0;
        let tax = 0;
        let complete = true;
        for (const row of items.children) {
            const inputs = Array.from(row.querySelectorAll("[data-key]"));
            const lineTotal = row.querySelector("[data-line-total]");
            if (inputs.some((input) => input.value === "" || !input.validity.valid)) {
                complete = false;
                lineTotal.textContent = "—";
                continue;
            }
            const [, quantity, unitPrice, taxRate] = inputs.map((input) => Number(input.value));
            const amounts = lineAmounts(quantity, unitPrice, taxRate);
            subtotal += amounts.subtotal;
            tax += amounts.tax;
            lineTotal.textContent = formatMoney((amounts.subtotal + amounts.tax) / 100);
        }
        for (const [id, amount] of [["subtotal", subtotal], ["tax", tax], ["total", subtotal + tax]]) {
            const output = element(id);
            const formatted = complete ? formatMoney(amount / 100) : "—";
            if (output.textContent !== formatted) output.textContent = formatted;
        }
    }

    function clearErrors() {
        for (const message of form.querySelectorAll(".field-error")) message.textContent = "";
        for (const input of form.querySelectorAll("[aria-invalid]")) input.removeAttribute("aria-invalid");
        showMessage(error, "");
    }

    function showErrors(failure) {
        let firstInvalid;
        let message = failure.form || failure.items;
        for (const [key, text] of Object.entries(failure)) {
            // The API uses zero-based keys such as items.0.quantity.
            const match = key.match(/^items\.([0-9]+)\.([A-Za-z]+)$/);
            const input = match
                ? items.children[Number(match[1])]?.querySelector('[data-key="' + match[2] + '"]')
                : formFields.get(key);
            if (input) {
                input.setAttribute("aria-invalid", "true");
                input.parentElement.querySelector(".field-error").textContent = text;
                firstInvalid ??= input;
            }
        }
        if (!message) {
            message = firstInvalid ? "Check the highlighted fields." : "The request failed. Please try again.";
        }
        showMessage(error, message);
        firstInvalid?.focus();
    }

    addButton.addEventListener("click", () => addItem(true));
    undoButton.addEventListener("click", () => {
        if (!removedItem || items.children.length >= 50) return;
        const { row, index } = removedItem;
        items.insertBefore(row, items.children[index] || null);
        removedItem = undefined;
        undoStrip.hidden = true;
        element("undo-message").textContent = "";
        refreshRows();
        row.querySelector("select").focus();
    });
    items.addEventListener("input", renderTotals);
    customer.addEventListener("change", updatePreviewDetails);
    dueDate.addEventListener("input", updatePreviewDetails);
    for (const [button, date] of dueTerms) {
        button.addEventListener("click", () => {
            dueDate.value = date;
            dueDate.dispatchEvent(new Event("input", { bubbles: true }));
        });
    }
    form.addEventListener("input", (event) => {
        const input = event.target;
        if (input.getAttribute("aria-invalid") !== "true") return;
        input.removeAttribute("aria-invalid");
        input.parentElement.querySelector(".field-error").textContent = "";
        if (!form.querySelector("[aria-invalid]") && error.textContent === "Check the highlighted fields.") {
            showMessage(error, "");
        }
    });
    addItem(false);
    updatePreviewDetails();
    fields.disabled = false;
    if (!options.customers.length || !catalog.size) {
        fields.disabled = true;
        showMessage(error, "Add at least one customer and one catalog item before creating an invoice.");
    }

    form.addEventListener("submit", async (event) => {
        event.preventDefault();
        if (busy) return;
        clearErrors();
        busy = true;
        send.disabled = true;
        setButtonPending(send, "Sending invoice…");
        const lines = Array.from(items.children, (row) => Object.fromEntries(
            Array.from(row.querySelectorAll("[data-key]"), (input) => [input.dataset.key, Number(input.value)])
        ));
        fields.disabled = true;
        form.setAttribute("aria-busy", "true");
        try {
            const result = await api("", {
                requestId,
                customerId: Number(customer.value),
                dueDate: dueDate.value,
                items: lines
            });
            openInvoiceResult(result.id);
        } catch (failure) {
            fields.disabled = false;
            send.disabled = false;
            form.removeAttribute("aria-busy");
            clearButtonPending(send);
            busy = false;
            showErrors(failure);
        }
    });
}

async function setupResult() {
    const id = invoiceId();
    const error = element("operation-error");
    const email = element("customer-email");
    const emailError = element("email-error");
    const emailForm = element("email-form");
    const saveEmail = emailForm.querySelector("button");
    const resend = element("resend");
    const retryPanel = element("retry-panel");
    const heading = element("result-number");
    const dispatch = element("dispatch-state");
    const message = element("dispatch-message");
    const paymentStatus = element("result-status");
    let savedEmail = "";
    let busy = false;

    function render(result, note) {
        const statuses = { DRAFT: "Draft", PENDING_PAYMENT: "Pending payment", OVERDUE: "Overdue", PAID: "Paid" };
        const outcomes = {
            SENT: {
                title: result.simulated ? "Demo dispatch complete" : "Invoice sent",
                detail: result.simulated ? "The demo marked this invoice as sent." : "The mail server accepted the invoice email."
            },
            EMAIL_REQUIRED: {
                title: "Recipient email needed",
                detail: "This invoice is saved as a draft. Add a valid email address below."
            },
            SEND_FAILED: {
                title: "Invoice could not be sent",
                detail: "Your draft is saved. You can resend the same invoice."
            }
        };
        const outcome = outcomes[result.dispatchStatus];
        const sent = result.dispatchStatus === "SENT";
        heading.textContent = result.number;
        element("result-customer").textContent = result.customerName;
        element("result-email").textContent = result.customerEmail || "Missing";
        element("result-due-date").textContent = displayDate.format(new Date(result.dueDate));
        paymentStatus.textContent = statuses[result.paymentStatus];
        paymentStatus.dataset.status = result.paymentStatus;
        element("result-total").textContent = currencyFormatter(result.currency)(result.total);
        dispatch.dataset.tone = note || sent ? "success" : "warning";
        element("dispatch-title").textContent = note ? "Email address saved" : outcome.title;
        element("dispatch-symbol").textContent = note || sent ? "✓" : "!";
        message.textContent = note || outcome.detail;
        element("result-details").hidden = false;
        retryPanel.hidden = sent;
        savedEmail = result.customerEmail || "";
        email.value = savedEmail;
    }

    async function update(path, body, button, pendingLabel, note) {
        // Saving an address and resending must not overlap for this invoice.
        if (busy) return;
        busy = true;
        showMessage(error, "");
        clearEmailError();
        saveEmail.disabled = true;
        resend.disabled = true;
        email.disabled = true;
        setButtonPending(button, pendingLabel);
        retryPanel.setAttribute("aria-busy", "true");
        let updated = false;
        try {
            render(await api("/" + encodeURIComponent(id) + path, body), note);
            updated = true;
        } catch (failure) {
            if (failure.email) {
                showEmailError(failure.email);
            } else {
                showMessage(error, failure.form || "The request failed. Please try again.");
            }
        } finally {
            clearButtonPending(button);
            retryPanel.removeAttribute("aria-busy");
            saveEmail.disabled = false;
            resend.disabled = false;
            email.disabled = false;
            busy = false;
        }
        if (emailError.textContent) email.focus();
        else if (updated && retryPanel.hidden) heading.focus();
        else if (updated && note) resend.focus();
        else button.focus();
    }

    function showEmailError(text) {
        emailError.textContent = text;
        email.setAttribute("aria-invalid", "true");
    }
    function clearEmailError() {
        emailError.textContent = "";
        email.removeAttribute("aria-invalid");
    }

    try {
        if (!id) throw { form: "Choose an invoice from the invoice form." };
        render(await api("/" + encodeURIComponent(id)));
    } catch (failure) {
        showMessage(error, failure.form || "Unable to load this invoice. Reload the page to try again.");
        return;
    }
    emailForm.addEventListener("submit", (event) => {
        event.preventDefault();
        update("/customer-email", { email: email.value }, saveEmail, "Saving email…", "You can resend the invoice now.");
    });
    email.addEventListener("input", clearEmailError);
    resend.addEventListener("click", () => {
        if (!savedEmail || email.value.trim() !== savedEmail) {
            showEmailError("Save a valid recipient email before resending.");
            email.focus();
            return;
        }
        update("/resend", {}, resend, "Resending invoice…");
    });
}

const form = element("invoice-form");
if (form) setupForm(form);
if (element("invoice-result")) setupResult();
