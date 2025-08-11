package com.hdfc.policy.models;

public class TermInsurancePolicy extends Policy {
    public TermInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    // Example formula: premium * term * 1.05 (lower multiplier)
    @Override
    public double calculateMaturityAmount() {
        return getPremiumAmount() * getTermYears() * 1.05;
    }
}
