package com.hdfc.policy;

import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.models.*;
import com.hdfc.policy.services.PolicyService;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // register policy creators - this keeps factory open for extension
        PolicyFactory.register("life", LifeInsurancePolicy::new);
        PolicyFactory.register("health", HealthInsurancePolicy::new);
        PolicyFactory.register("term", TermInsurancePolicy::new);

        PolicyService service = PolicyService.getInstance();

        // Add customers
        Customer c1 = new Customer("C001", "Alice", 34);
        Customer c2 = new Customer("C002", "Bob", 45);
        Customer c3 = new Customer("C003", "Charlie", 29);

        service.addCustomer(c1);
        service.addCustomer(c2);
        service.addCustomer(c3);

        // Purchase policies
        service.purchasePolicy("C001", "life", "P100", 5000.0, 20);
        service.purchasePolicy("C001", "health", "P101", 2000.0, 5);
        service.purchasePolicy("C002", "term", "P200", 3000.0, 10);
        service.purchasePolicy("C003", "life", "P300", 4500.0, 15);

        // List customers & policies
        System.out.println("All customers:");
        service.listAllCustomers().forEach(System.out::println);

        // Calculate total maturity
        System.out.println("Alice total maturity: " + service.calculateTotalMaturity("C001"));

        // Remove a policy
        service.removePolicy("C001", "P101");

        // Print details
        service.printCustomerDetails("C001");

        // Sorted customers by name
        System.out.println("Customers sorted by name:");
        service.customersSortedByName().forEach(System.out::println);

        // All policies sorted by premium
        System.out.println("All policies sorted by premium:");
        service.allPoliciesSortedByPremium().forEach(System.out::println);

        // Iterate examples
        System.out.println("Iteration examples:");
        service.iteratePoliciesExamples();

        // Export to Map<customerName, List<policyIds>>
        Map<String, java.util.List<String>> exported = service.exportCustomerPoliciesByName();
        System.out.println("Exported map: " + exported);

        // Remove customer
        service.removeCustomer("C002");

        System.out.println("Done.");
    }
}
