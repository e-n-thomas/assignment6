package com.hdfc.policy.exceptions;

public class PolicyNotFoundException extends RuntimeException {
    public PolicyNotFoundException(String id) {
        super("Policy not found: " + id);
    }
}
