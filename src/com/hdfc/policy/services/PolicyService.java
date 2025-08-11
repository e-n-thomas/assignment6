package com.hdfc.policy.services;

import com.hdfc.policy.models.*;
import com.hdfc.policy.repository.Repository;
import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.exceptions.*;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * Thread-safe Singleton that manages customers and policies.
 */
public class PolicyService {
    private static volatile PolicyService INSTANCE;
    private static final ReentrantLock lock = new ReentrantLock();

    // main repository for customers: id -> Customer
    private final Repository<Customer> customerRepo;

    private PolicyService() {
        this.customerRepo = new Repository<>(Customer::getCustomerId);
    }

    public static PolicyService getInstance() {
        if (INSTANCE == null) {
            lock.lock();
            try {
                if (INSTANCE == null) {
                    INSTANCE = new PolicyService();
                }
            } finally {
                lock.unlock();
            }
        }
        return INSTANCE;
    }

    // Add new customer
    public void addCustomer(Customer c) {
        customerRepo.add(c);
    }

    public Customer getCustomerById(String id) {
        Customer c = customerRepo.getById(id);
        if (c == null) throw new CustomerNotFoundException(id);
        return c;
    }

    public void removeCustomer(String id) {
        Customer removed = customerRepo.removeById(id);
        if (removed == null) throw new CustomerNotFoundException(id);
    }

    // Purchase (add) policy for existing customer via Factory
    public void purchasePolicy(String customerId, String policyType, String policyId, double premium, int termYears) {
        Customer c = getCustomerById(customerId);
        Policy p = PolicyFactory.createPolicy(policyType, policyId, premium, termYears);
        c.addPolicy(p);
    }

    // Remove policy
    public void removePolicy(String customerId, String policyId) {
        Customer c = getCustomerById(customerId);
        Policy removed = c.removePolicy(policyId);
        if (removed == null) throw new PolicyNotFoundException(policyId);
    }

    // List all customers
    public List<Customer> listAllCustomers() {
        return customerRepo.listAll();
    }

    // Print customer details and policies
    public void printCustomerDetails(String customerId) {
        Customer c = getCustomerById(customerId);
        System.out.println(c);
        c.getPolicies().values().forEach(System.out::println);
    }

    // Calculate total maturity for a customer
    public double calculateTotalMaturity(String customerId) {
        Customer c = getCustomerById(customerId);
        return c.getTotalMaturityAmount();
    }

    // Display all customers sorted by name (TreeMap)
    public List<Customer> customersSortedByName() {
        return customerRepo.asMap().values().stream()
                .sorted(Comparator.comparing(Customer::getName))
                .collect(Collectors.toList());
    }

    // Display all policies of all customers sorted by premiumAmount
    public List<Policy> allPoliciesSortedByPremium() {
        return customerRepo.asMap().values().stream()
                .flatMap(c -> c.getPolicies().values().stream())
                .sorted(Comparator.comparingDouble(Policy::getPremiumAmount))
                .collect(Collectors.toList());
    }

    // Iterate over policies using keySet, entrySet, forEach
    public void iteratePoliciesExamples() {
        // keySet
        for (Customer c : listAllCustomers()) {
            Set<String> keys = c.getPolicies().keySet();
            for (String key : keys) {
                System.out.println("keySet -> " + key);
            }
        }

        // entrySet
        for (Customer c : listAllCustomers()) {
            for (Map.Entry<String, Policy> e : c.getPolicies().entrySet()) {
                System.out.println("entrySet -> " + e.getKey() + " : " + e.getValue());
            }
        }

        // forEach (Java 8)
        listAllCustomers().forEach(c ->
                c.getPolicies().forEach((k, v) -> System.out.println("forEach -> " + k + " -> " + v))
        );
    }

    // Export customer data to Map<String, List<String>> (customerName -> list of policyIds)
    public Map<String, List<String>> exportCustomerPoliciesByName() {
        Map<String, List<String>> out = new HashMap<>();
        for (Customer c : listAllCustomers()) {
            List<String> policyIds = c.getPolicies().values().stream()
                    .map(Policy::getPolicyId)
                    .collect(Collectors.toList());
            out.put(c.getName(), policyIds);
        }
        return out;
    }
}
