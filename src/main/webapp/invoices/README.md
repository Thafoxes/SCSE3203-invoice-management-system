# Invoice views

Open `<context-path>/invoices/new.html?demo=1` to try the screens with sample data. Maple Studio simulates a successful dispatch. Cedar Office starts without an email address and exercises updating the recipient and resending the same invoice.

The default page at `<context-path>/invoices/new.html` uses the application's JSON endpoints. The view uses paths relative to the application context.

| Request | Expected response |
| --- | --- |
| `GET /api/invoices/form` | `customers[{id,name}]`, `catalog[{id,name,unitPrice,taxRate}]`, `issueDate`, `currency` |
| `POST /api/invoices` | Accept `requestId`, `customerId`, `dueDate` and `items[{catalogItemId,quantity,unitPrice,taxRate}]`. Return the saved invoice result. |
| `GET /api/invoices/{id}` | Return the invoice result. |
| `POST /api/invoices/{id}/customer-email` | Accept `{email}` and return the updated result. |
| `POST /api/invoices/{id}/resend` | Accept `{}` and return the result for the existing invoice. |

An invoice result has `id`, `number`, `customerName`, `customerEmail`, `dueDate`, `total`, `currency`, `paymentStatus` and `dispatchStatus`. Dates use ISO calendar format. Tax rates are percentages, such as `8` for 8%. The client previews totals with tax rounded per line. The service supplies the final total.

Payment status values are `DRAFT`, `PENDING_PAYMENT`, `OVERDUE` and `PAID`. Dispatch status values are `SENT`, `EMAIL_REQUIRED` and `SEND_FAILED`. Validation errors use a flat JSON field map such as `{"items.0.quantity":"Enter a positive quantity."}` with HTTP 400 or 422.

`invoice.js` handles screen state and input. `invoice-api.js` owns navigation and calls to the Controller. `invoice-demo.js` is loaded only when the URL explicitly selects demo mode.
