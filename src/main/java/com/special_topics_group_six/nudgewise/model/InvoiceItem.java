package com.special_topics_group_six.nudgewise.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class InvoiceItem {
    private int invoiceItemId;
    private String invoiceId;
    private String itemId;
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal lineTotalExclTax;
    private BigDecimal lineTaxAmount;
    private BigDecimal lineTotalInclTax;

    public InvoiceItem() {
    }

    public InvoiceItem(String invoiceId, String itemId, int quantity, BigDecimal unitPrice,
                       BigDecimal lineTotalExclTax, BigDecimal lineTaxAmount,
                       BigDecimal lineTotalInclTax) {
        this.invoiceId = invoiceId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.lineTotalExclTax = lineTotalExclTax;
        this.lineTaxAmount = lineTaxAmount;
        this.lineTotalInclTax = lineTotalInclTax;
    }

    public InvoiceItem(int invoiceItemId, String invoiceId, String itemId, int quantity,
                       BigDecimal unitPrice, BigDecimal lineTotalExclTax,
                       BigDecimal lineTaxAmount, BigDecimal lineTotalInclTax) {
        this(invoiceId, itemId, quantity, unitPrice, lineTotalExclTax,
                lineTaxAmount, lineTotalInclTax);
        this.invoiceItemId = invoiceItemId;
    }

    public void computeLineTotals(TaxPolicy tax) {
        if (tax == null) {
            throw new IllegalArgumentException("Tax policy must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalStateException("Quantity must be greater than zero");
        }
        if (unitPrice == null || unitPrice.signum() < 0) {
            throw new IllegalStateException("Unit price must be set and non-negative");
        }

        BigDecimal enteredAmount = unitPrice.multiply(BigDecimal.valueOf(quantity));
        lineTaxAmount = tax.calculateTax(enteredAmount);
        if (tax.isInclusive()) {
            lineTotalInclTax = enteredAmount.setScale(2, RoundingMode.HALF_UP);
            lineTotalExclTax = lineTotalInclTax.subtract(lineTaxAmount);
        } else {
            lineTotalExclTax = enteredAmount.setScale(2, RoundingMode.HALF_UP);
            lineTotalInclTax = lineTotalExclTax.add(lineTaxAmount);
        }
    }

    public int getInvoiceItemId() { return invoiceItemId; }
    public void setInvoiceItemId(int invoiceItemId) { this.invoiceItemId = invoiceItemId; }
    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }
    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public BigDecimal getLineTotalExclTax() { return lineTotalExclTax; }
    public void setLineTotalExclTax(BigDecimal lineTotalExclTax) { this.lineTotalExclTax = lineTotalExclTax; }
    public BigDecimal getLineTaxAmount() { return lineTaxAmount; }
    public void setLineTaxAmount(BigDecimal lineTaxAmount) { this.lineTaxAmount = lineTaxAmount; }
    public BigDecimal getLineTotalInclTax() { return lineTotalInclTax; }
    public void setLineTotalInclTax(BigDecimal lineTotalInclTax) { this.lineTotalInclTax = lineTotalInclTax; }
}
