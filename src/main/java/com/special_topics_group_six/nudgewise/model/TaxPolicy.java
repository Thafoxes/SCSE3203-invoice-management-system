package com.special_topics_group_six.nudgewise.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TaxPolicy {
    private String taxPolicyId;
    private String sellerId;
    private String taxCode;
    private String taxName;
    private BigDecimal taxRate;
    private boolean inclusive;

    public TaxPolicy() {
    }

    public TaxPolicy(String sellerId, String taxCode, String taxName,
                     BigDecimal taxRate, boolean inclusive) {
        this.sellerId = sellerId;
        this.taxCode = taxCode;
        this.taxName = taxName;
        this.taxRate = taxRate;
        this.inclusive = inclusive;
    }

    public TaxPolicy(String taxPolicyId, String sellerId, String taxCode, String taxName,
                     BigDecimal taxRate, boolean inclusive) {
        this(sellerId, taxCode, taxName, taxRate, inclusive);
        this.taxPolicyId = taxPolicyId;
    }

    public BigDecimal calculateTax(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount must not be null");
        }
        if (taxRate == null || taxRate.signum() < 0) {
            throw new IllegalStateException("Tax rate must be set and non-negative");
        }
        BigDecimal tax;
        if (inclusive) {
            BigDecimal divisor = BigDecimal.ONE.add(taxRate);
            tax = amount.subtract(amount.divide(divisor, 10, RoundingMode.HALF_UP));
        } else {
            tax = amount.multiply(taxRate);
        }
        return tax.setScale(2, RoundingMode.HALF_UP);
    }

    public String getTaxPolicyId() {
        return taxPolicyId;
    }

    public void setTaxPolicyId(String taxPolicyId) {
        this.taxPolicyId = taxPolicyId;
    }

    public String getSellerId() {
        return sellerId;
    }

    public void setSellerId(String sellerId) {
        this.sellerId = sellerId;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public String getTaxName() {
        return taxName;
    }

    public void setTaxName(String taxName) {
        this.taxName = taxName;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }

    public boolean isInclusive() {
        return inclusive;
    }

    public void setInclusive(boolean inclusive) {
        this.inclusive = inclusive;
    }
}
