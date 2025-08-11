package com.hdfc.policy.models;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class Customer {
    private final String customerId;
    private String name;
    private int age;
    // policies map: policyId -> Policy
    private final Map<String, Policy> policies = new ConcurrentHashMap<>();

    public Customer(String customerId, String name, int age) {
        if (customerId == null) throw new IllegalArgumentException("customerId null");
        this.customerId = customerId;
        this.name = name;
        this.age = age;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }

    public Map<String, Policy> getPolicies() { return Collections.unmodifiableMap(policies); }

    public void addPolicy(Policy p) {
        policies.put(p.getPolicyId(), p);
    }

    public Policy removePolicy(String policyId) {
        return policies.remove(policyId);
    }

    public double getTotalMaturityAmount() {
        double total = 0;
        for (Policy p : policies.values()) total += p.calculateMaturityAmount();
        return total;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer c = (Customer) o;
        return customerId.equals(c.customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }

    @Override
    public String toString() {
        return "Customer{" + customerId + "," + name + "," + age + "}";
    }
}
