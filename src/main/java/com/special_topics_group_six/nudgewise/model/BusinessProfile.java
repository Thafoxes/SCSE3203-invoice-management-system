package com.special_topics_group_six.nudgewise.model;

public class BusinessProfile {
    private String sellerId;
    private String businessName;
    private String registrationNo;
    private String branchName;
    private String address;
    private String sstRegistrationId;
    private String beneficiaryName;
    private String bankName;
    private String bankAccountNo;
    private String swiftCode;

    public BusinessProfile() {
    }

    public BusinessProfile(String businessName, String registrationNo, String branchName,
                           String address, String sstRegistrationId, String beneficiaryName,
                           String bankName, String bankAccountNo, String swiftCode) {
        this.businessName = businessName;
        this.registrationNo = registrationNo;
        this.branchName = branchName;
        this.address = address;
        this.sstRegistrationId = sstRegistrationId;
        this.beneficiaryName = beneficiaryName;
        this.bankName = bankName;
        this.bankAccountNo = bankAccountNo;
        this.swiftCode = swiftCode;
    }

    public BusinessProfile(String sellerId, String businessName, String registrationNo,
                           String branchName, String address, String sstRegistrationId,
                           String beneficiaryName, String bankName, String bankAccountNo,
                           String swiftCode) {
        this(businessName, registrationNo, branchName, address, sstRegistrationId,
                beneficiaryName, bankName, bankAccountNo, swiftCode);
        this.sellerId = sellerId;
    }

    public BusinessProfile(String businessName, String registrationNo, String branchName, String address, String sstRegistrationId, String beneficiaryName, String bankName, String bankAccountNo) {
        this(businessName, registrationNo, branchName, address, sstRegistrationId,
                beneficiaryName, bankName, bankAccountNo, null);
    }



    public String getSellerId() { return sellerId; }
    public void setSellerId(String sellerId) { this.sellerId = sellerId; }
    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }
    public String getRegistrationNo() { return registrationNo; }
    public void setRegistrationNo(String registrationNo) { this.registrationNo = registrationNo; }
    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getSstRegistrationId() { return sstRegistrationId; }
    public void setSstRegistrationId(String sstRegistrationId) { this.sstRegistrationId = sstRegistrationId; }
    public String getBeneficiaryName() { return beneficiaryName; }
    public void setBeneficiaryName(String beneficiaryName) { this.beneficiaryName = beneficiaryName; }
    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }
    public String getBankAccountNo() { return bankAccountNo; }
    public void setBankAccountNo(String bankAccountNo) { this.bankAccountNo = bankAccountNo; }
    public String getSwiftCode() { return swiftCode; }
    public void setSwiftCode(String swiftCode) { this.swiftCode = swiftCode; }
}
