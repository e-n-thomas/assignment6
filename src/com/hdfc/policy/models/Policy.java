package com.hdfc.policy.models;

import com.hdfc.policy.models.PolicyFeatures;
import java.util.Objects;

public abstract class Policy implements PolicyFeatures {
    private final String policyId;
    private double premiumAmount;
    private int termYears;

    public Policy(String policyId, double premiumAmount, int termYears) {
        if (policyId == null) throw new IllegalArgumentException("policyId null");
        this.policyId = policyId;
        this.premiumAmount = premiumAmount;
        this.termYears = termYears;
    }

    public final String getPolicyId() { return policyId; }
    public double getPremiumAmount() { return premiumAmount; }
    public int getTermYears() { return termYears; }

    public void setPremiumAmount(double premiumAmount) { this.premiumAmount = premiumAmount; }
    public void setTermYears(int termYears) { this.termYears = termYears; }

    public abstract double calculateMaturityAmount();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Policy)) return false;
        Policy policy = (Policy) o;
        return policyId.equals(policy.policyId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(policyId);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + policyId + ", premium=" + premiumAmount + ", term=" + termYears + "}";
    }
}
