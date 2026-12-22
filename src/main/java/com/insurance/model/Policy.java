package com.insurance.model;

import java.sql.Date;

public class Policy {
    private int policyId;
    private String policyName;
    private String policyType;
    private String customerName;
    private double premiumAmount;
    private int durationYears;
    private Date startDate;
    
    public Policy() {
    }
    public Policy(String policyName, String policyType,
                  String customerName, double premiumAmount,
                  int durationYears, Date startDate) {
        this.policyName = policyName;
        this.policyType = policyType;
        this.customerName = customerName;
        this.premiumAmount = premiumAmount;
        this.durationYears = durationYears;
        this.startDate = startDate;
    }
    public int getPolicyId() {
        return policyId;
    }
    public void setPolicyId(int policyId) {
        this.policyId = policyId;
    }
    public String getPolicyName() {
        return policyName;
    }
    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }
    public String getPolicyType() {
        return policyType;
    }
    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public double getPremiumAmount() {
        return premiumAmount;
    }
    public void setPremiumAmount(double premiumAmount) {
        this.premiumAmount = premiumAmount;
    }
    public int getDurationYears() {
        return durationYears;
    }
    public void setDurationYears(int durationYears) {
        this.durationYears = durationYears;
    }
    public Date getStartDate() {
        return startDate;
    }
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }
}
