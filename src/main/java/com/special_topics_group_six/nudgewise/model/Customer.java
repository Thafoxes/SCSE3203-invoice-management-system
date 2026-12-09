package com.special_topics_group_six.nudgewise.model;

import java.util.regex.Pattern;

public class Customer {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$", Pattern.CASE_INSENSITIVE);

    private String customerId;
    private String customerName;
    private String billingAddress;
    private String phoneNo;
    private String primaryEmail;
    private boolean suppressReminders;

    public Customer() {
    }

    public Customer(String customerName, String billingAddress, String phoneNo,
                    String primaryEmail, boolean suppressReminders) {
        this.customerName = customerName;
        this.billingAddress = billingAddress;
        this.phoneNo = phoneNo;
        this.primaryEmail = primaryEmail;
        this.suppressReminders = suppressReminders;
    }

    public Customer(String customerId, String customerName, String billingAddress,
                    String phoneNo, String primaryEmail, boolean suppressReminders) {
        this(customerName, billingAddress, phoneNo, primaryEmail, suppressReminders);
        this.customerId = customerId;
    }

    public boolean hasValidEmail() {
        return primaryEmail != null
                && !primaryEmail.trim().isEmpty()
                && EMAIL_PATTERN.matcher(primaryEmail.trim()).matches();
    }

    public void updateEmail(String newEmail) {
        if (newEmail == null || newEmail.trim().isEmpty()
                || !EMAIL_PATTERN.matcher(newEmail.trim()).matches()) {
            throw new IllegalArgumentException("A valid email address is required");
        }
        this.primaryEmail = newEmail.trim();
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getBillingAddress() { return billingAddress; }
    public void setBillingAddress(String billingAddress) { this.billingAddress = billingAddress; }
    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }
    public String getPrimaryEmail() { return primaryEmail; }
    public void setPrimaryEmail(String primaryEmail) { this.primaryEmail = primaryEmail; }
    public boolean isSuppressReminders() { return suppressReminders; }
    public void setSuppressReminders(boolean suppressReminders) { this.suppressReminders = suppressReminders; }
}
