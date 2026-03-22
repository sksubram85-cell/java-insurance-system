import java.util.ArrayList;

public class InsuranceSystem {
    private ArrayList<Customer> customers;
    private ArrayList<Policy> policies;

    public InsuranceSystem() {
        customers = new ArrayList<>();
        policies = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        if (findCustomerById(customer.getCustomerId()) != null) {
            System.out.println("Customer ID already exists.");
            return;
        }
        customers.add(customer);
        System.out.println("Customer added successfully.");
    }

    public void addPolicy(int policyId, String policyType, int customerId) {
        if (findPolicyById(policyId) != null) {
            System.out.println("Policy ID already exists.");
            return;
        }

        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        Policy policy = new Policy(policyId, policyType, customerId, customer.getAge());
        policies.add(policy);
        System.out.println("Policy created successfully.");
    }

    public Customer findCustomerById(int customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }
        return null;
    }

    public Policy findPolicyById(int policyId) {
        for (Policy policy : policies) {
            if (policy.getPolicyId() == policyId) {
                return policy;
            }
        }
        return null;
    }

    public void cancelPolicy(int policyId) {
        Policy policy = findPolicyById(policyId);
        if (policy == null) {
            System.out.println("Policy not found.");
            return;
        }

        if (!policy.isActive()) {
            System.out.println("Policy is already inactive.");
            return;
        }

        policy.cancelPolicy();
        System.out.println("Policy canceled successfully.");
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer customer : customers) {
            customer.displayInfo();
        }
    }

    public void displayAllPolicies() {
        if (policies.isEmpty()) {
            System.out.println("No policies found.");
            return;
        }

        for (Policy policy : policies) {
            policy.displayInfo();
        }
    }

    public void displayActivePolicies() {
        boolean found = false;

        for (Policy policy : policies) {
            if (policy.isActive()) {
                policy.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No active policies found.");
        }
    }

    public void searchPoliciesByCustomerId(int customerId) {
        boolean found = false;

        for (Policy policy : policies) {
            if (policy.getCustomerId() == customerId) {
                policy.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No policies found for this customer.");
        }
    }
}