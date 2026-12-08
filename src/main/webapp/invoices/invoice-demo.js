const customers = [
    { id: 1, name: "Maple Studio", email: "accounts@maple.example" },
    { id: 2, name: "Cedar Office", email: "" }
];
const catalog = [
    { id: 11, name: "Design consultation", unitPrice: 125, taxRate: 8 },
    { id: 12, name: "Monthly support", unitPrice: 240, taxRate: 8 },
    { id: 13, name: "Project materials", unitPrice: 35.50, taxRate: 0 }
];
// Keep sample invoices in this tab so the result page can reopen them.
const storageKey = "nudgewise.invoice-view.demo.v1";
const currency = "MYR";

export function demoRequest(path, body) {
    if (path === "/form") {
        return { customers, catalog, currency, issueDate: new Date().toISOString().slice(0, 10) };
    }
    const state = JSON.parse(sessionStorage.getItem(storageKey) || '{"invoices":{}}');
    if (path === "") {
        const duplicate = Object.values(state.invoices).find((invoice) => invoice.requestId === body.requestId);
        if (duplicate) return duplicate;
        const customer = customers.find((entry) => entry.id === body.customerId);
        if (!customer) throw { customerId: "Choose a customer from the list." };
        const id = 1001 + Object.keys(state.invoices).length;
        const invoice = {
            id, requestId: body.requestId, number: "INV-" + id, customerName: customer.name,
            customerEmail: customer.email, dueDate: body.dueDate, currency, simulated: true,
            total: body.items.reduce((sum, item) => {
                const cents = item.quantity * Math.round(item.unitPrice * 100);
                const rate = Math.round(item.taxRate * 100);
                return sum + cents + Number((BigInt(cents) * BigInt(rate) + 5000n) / 10000n);
            }, 0) / 100
        };
        send(invoice);
        state.invoices[id] = invoice;
        save(state);
        return invoice;
    }
    const [, id, action] = path.split("/");
    const invoice = state.invoices[id];
    if (!invoice) throw { form: "This demo invoice could not be found in this tab." };
    if (action === "customer-email") {
        const email = body.email.trim();
        if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) throw { email: "Enter a valid email address." };
        invoice.customerEmail = email;
        save(state);
    }
    if (action === "resend") {
        send(invoice);
        save(state);
    }
    return invoice;
}

function send(invoice) {
    invoice.paymentStatus = invoice.customerEmail ? "PENDING_PAYMENT" : "DRAFT";
    invoice.dispatchStatus = invoice.customerEmail ? "SENT" : "EMAIL_REQUIRED";
}

function save(state) {
    sessionStorage.setItem(storageKey, JSON.stringify(state));
}
