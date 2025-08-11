package com.hdfc.policy.models;

public class HealthInsurancePolicy extends Policy {
    public HealthInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    // Example formula: premium * term + (term * 1000)
    @Override
    public double calculateMaturityAmount() {
        return getPremiumAmount() * getTermYears() + (getTermYears() * 1000);
    }
}
