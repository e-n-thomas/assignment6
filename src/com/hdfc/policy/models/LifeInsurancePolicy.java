package com.hdfc.policy.models;

public class LifeInsurancePolicy extends Policy {
    public LifeInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    // Example formula: premiumAmount * termYears * 1.2
    @Override
    public double calculateMaturityAmount() {
        return getPremiumAmount() * getTermYears() * 1.2;
    }
}
