const demo = new URLSearchParams(window.location.search).get("demo") === "1";
// Keep requests under the deployed WAR's context path.
const apiRoot = new URL("../api/invoices", import.meta.url).href;

if (demo) {
    for (const link of document.querySelectorAll("[data-form-link]")) link.href = "new.html?demo=1";
    for (const link of document.querySelectorAll("[data-demo-link]")) link.hidden = true;
    for (const notice of document.querySelectorAll("[data-demo-note]")) notice.hidden = false;
}

export function invoiceId() {
    return new URLSearchParams(window.location.search).get("id");
}

export function openInvoiceResult(id) {
    const url = new URL("result.html", import.meta.url);
    url.searchParams.set("id", id);
    if (demo) url.searchParams.set("demo", "1");
    window.location.assign(url.href);
}

export async function api(path, body) {
    if (demo) {
        // Use the same response shape without calling the server.
        const { demoRequest } = await import("./invoice-demo.js");
        return demoRequest(path, body);
    }
    const response = await fetch(apiRoot + path, body === undefined ? {} : {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body)
    });
    if (response.ok) return response.json();
    if (response.status === 404) {
        throw { form: path === "/form" ? "Invoice services are unavailable. Try the demo." : "This invoice could not be found." };
    }
    if ([400, 422].includes(response.status)) {
        const errors = await response.json().catch(() => null);
        if (errors) throw errors;
    }
    throw { form: "The request could not be completed. Please try again." };
}
