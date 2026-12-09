package com.special_topics_group_six.nudgewise.model;

public class Policy {
    private String policyId;
    private String sellerId;
    private String paymentTerms;
    private int gracePeriodDays;
    private String termsAndConditions;
    private String disclaimerUrl;

    public Policy() {
    }

    public Policy(String sellerId, String paymentTerms, int gracePeriodDays,
                  String termsAndConditions, String disclaimerUrl) {
        this.sellerId = sellerId;
        this.paymentTerms = paymentTerms;
        this.gracePeriodDays = gracePeriodDays;
        this.termsAndConditions = termsAndConditions;
        this.disclaimerUrl = disclaimerUrl;
    }

    public Policy(String policyId, String sellerId, String paymentTerms, int gracePeriodDays,
                  String termsAndConditions, String disclaimerUrl) {
        this(sellerId, paymentTerms, gracePeriodDays, termsAndConditions, disclaimerUrl);
        this.policyId = policyId;
    }

    public String getPolicyId() { return policyId; }
    public void setPolicyId(String policyId) { this.policyId = policyId; }
    public String getSellerId() { return sellerId; }
    public void setSellerId(String sellerId) { this.sellerId = sellerId; }
    public String getPaymentTerms() { return paymentTerms; }
    public void setPaymentTerms(String paymentTerms) { this.paymentTerms = paymentTerms; }
    public int getGracePeriodDays() { return gracePeriodDays; }
    public void setGracePeriodDays(int gracePeriodDays) { this.gracePeriodDays = gracePeriodDays; }
    public String getTermsAndConditions() { return termsAndConditions; }
    public void setTermsAndConditions(String termsAndConditions) { this.termsAndConditions = termsAndConditions; }
    public String getDisclaimerUrl() { return disclaimerUrl; }
    public void setDisclaimerUrl(String disclaimerUrl) { this.disclaimerUrl = disclaimerUrl; }
}
