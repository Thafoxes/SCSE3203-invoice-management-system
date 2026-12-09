package com.special_topics_group_six.nudgewise.model;

import com.special_topics_group_six.nudgewise.model.enums.InvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private static final BigDecimal ZERO = new BigDecimal("0.00");

    private String invoiceId;
    private String refNo;
    private String code;
    private String customerId;
    private String sellerId;
    private String policyId;
    private LocalDate issueDate;
    private LocalTime issueTime;
    private LocalDate dueDate;
    private String paymentMode;
    private String issuedBy;
    private String salesPerson;
    private BigDecimal subtotalExclTax = ZERO;
    private BigDecimal totalTax = ZERO;
    private BigDecimal depositAmount = ZERO;
    private BigDecimal totalBalanceDue = ZERO;
    private String remark;
    private InvoiceStatus status;
    private String pdfFilePath;
    private List<InvoiceItem> items = new ArrayList<InvoiceItem>();

    public Invoice() {
    }

    public Invoice(String refNo, String code, String customerId, String sellerId, String policyId, LocalDate issueDate, LocalTime issueTime, LocalDate dueDate, String paymentMode, String issuedBy, String salesPerson, BigDecimal subtotalExclTax, BigDecimal totalTax, BigDecimal depositAmount, BigDecimal totalBalanceDue, String remark, InvoiceStatus status, String pdfFilePath, List<InvoiceItem> items) {
        this(java.util.UUID.randomUUID().toString(), refNo, code, customerId, sellerId, policyId,
                issueDate, issueTime, dueDate, paymentMode, issuedBy, salesPerson,
                subtotalExclTax, totalTax, depositAmount, totalBalanceDue, remark, status,
                pdfFilePath, items);
    }

    public Invoice(String invoiceId, String refNo, String code, String customerId, String sellerId,
                   String policyId, LocalDate issueDate, LocalTime issueTime, LocalDate dueDate,
                   String paymentMode, String issuedBy, String salesPerson,
                   BigDecimal subtotalExclTax, BigDecimal totalTax, BigDecimal depositAmount,
                   BigDecimal totalBalanceDue, String remark, InvoiceStatus status,
                   String pdfFilePath, List<InvoiceItem> items) {
        this.invoiceId = invoiceId;
        this.refNo = refNo;
        this.code = code;
        this.customerId = customerId;
        this.sellerId = sellerId;
        this.policyId = policyId;
        this.issueDate = issueDate;
        this.issueTime = issueTime;
        this.dueDate = dueDate;
        this.paymentMode = paymentMode;
        this.issuedBy = issuedBy;
        this.salesPerson = salesPerson;
        this.subtotalExclTax = subtotalExclTax;
        this.totalTax = totalTax;
        this.depositAmount = depositAmount;
        this.totalBalanceDue = totalBalanceDue;
        this.remark = remark;
        this.status = status;
        this.pdfFilePath = pdfFilePath;
        this.items = items;
    }

    public void recalculateTotals() {
        BigDecimal subtotal = ZERO;
        BigDecimal taxTotal = ZERO;
        if (items != null) {
            for (InvoiceItem item : items) {
                if (item != null) {
                    subtotal = subtotal.add(valueOrZero(item.getLineTotalExclTax()));
                    taxTotal = taxTotal.add(valueOrZero(item.getLineTaxAmount()));
                }
            }
        }
        subtotalExclTax = subtotal;
        totalTax = taxTotal;
        totalBalanceDue = subtotal.add(taxTotal).subtract(valueOrZero(depositAmount));
    }

    public void updateStatus(InvoiceStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Invoice status must not be null");
        }
        if (status == null) {
            status = newStatus;
            return;
        }
        if (status == newStatus) {
            return;
        }
        if (!isAllowedTransition(status, newStatus)) {
            throw new IllegalStateException("Cannot transition invoice from " + status + " to " + newStatus);
        }
        status = newStatus;
    }

    private boolean isAllowedTransition(InvoiceStatus current, InvoiceStatus next) {
        switch (current) {
            case DRAFT:
                return next == InvoiceStatus.PENDING_PAYMENT || next == InvoiceStatus.SENT;
            case PENDING_PAYMENT:
                return next == InvoiceStatus.SENT || next == InvoiceStatus.PAID || next == InvoiceStatus.OVERDUE;
            case SENT:
                return next == InvoiceStatus.PAID || next == InvoiceStatus.OVERDUE;
            case OVERDUE:
                return next == InvoiceStatus.PAID;
            case PAID:
            default:
                return false;
        }
    }

    private BigDecimal valueOrZero(BigDecimal value) {
        return value == null ? ZERO : value;
    }

    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }
    public String getRefNo() { return refNo; }
    public void setRefNo(String refNo) { this.refNo = refNo; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getSellerId() { return sellerId; }
    public void setSellerId(String sellerId) { this.sellerId = sellerId; }
    public String getPolicyId() { return policyId; }
    public void setPolicyId(String policyId) { this.policyId = policyId; }
    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }
    public LocalTime getIssueTime() { return issueTime; }
    public void setIssueTime(LocalTime issueTime) { this.issueTime = issueTime; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
    public String getIssuedBy() { return issuedBy; }
    public void setIssuedBy(String issuedBy) { this.issuedBy = issuedBy; }
    public String getSalesPerson() { return salesPerson; }
    public void setSalesPerson(String salesPerson) { this.salesPerson = salesPerson; }
    public BigDecimal getSubtotalExclTax() { return subtotalExclTax; }
    public void setSubtotalExclTax(BigDecimal subtotalExclTax) { this.subtotalExclTax = subtotalExclTax; }
    public BigDecimal getTotalTax() { return totalTax; }
    public void setTotalTax(BigDecimal totalTax) { this.totalTax = totalTax; }
    public BigDecimal getDepositAmount() { return depositAmount; }
    public void setDepositAmount(BigDecimal depositAmount) { this.depositAmount = depositAmount; }
    public BigDecimal getTotalBalanceDue() { return totalBalanceDue; }
    public void setTotalBalanceDue(BigDecimal totalBalanceDue) { this.totalBalanceDue = totalBalanceDue; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public InvoiceStatus getStatus() { return status; }
    public void setStatus(InvoiceStatus status) { this.status = status; }
    public String getPdfFilePath() { return pdfFilePath; }
    public void setPdfFilePath(String pdfFilePath) { this.pdfFilePath = pdfFilePath; }
    public List<InvoiceItem> getItems() { return items; }
    public void setItems(List<InvoiceItem> items) { this.items = items; }
}
