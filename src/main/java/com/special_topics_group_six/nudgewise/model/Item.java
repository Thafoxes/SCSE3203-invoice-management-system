package com.special_topics_group_six.nudgewise.model;

import java.math.BigDecimal;

public class Item {
    private String itemId;
    private String skuCode;
    private String description;
    private BigDecimal unitPrice;
    private String taxPolicyId;
    private boolean active;

    public Item() {
    }

    public Item(String skuCode, String description, BigDecimal unitPrice,
                String taxPolicyId, boolean active) {
        this.skuCode = skuCode;
        this.description = description;
        this.unitPrice = unitPrice;
        this.taxPolicyId = taxPolicyId;
        this.active = active;
    }

    public Item(String itemId, String skuCode, String description, BigDecimal unitPrice, String taxPolicyId, boolean active) {
        this(skuCode, description, unitPrice, taxPolicyId, active);
        this.itemId = itemId;
    }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }
    public String getSkuCode() { return skuCode; }
    public void setSkuCode(String skuCode) { this.skuCode = skuCode; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public String getTaxPolicyId() { return taxPolicyId; }
    public void setTaxPolicyId(String taxPolicyId) { this.taxPolicyId = taxPolicyId; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
