import java.util.Scanner;

public class InsuranceApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InsuranceSystem system = new InsuranceSystem();

        while (true) {
            System.out.println("\n=== Insurance Policy Management System ===");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Policy");
            System.out.println("3. Cancel Policy");
            System.out.println("4. View All Customers");
            System.out.println("5. View All Policies");
            System.out.println("6. View Active Policies");
            System.out.println("7. Search Policies by Customer ID");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter customer ID: ");
                int customerId = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter customer name: ");
                String name = scanner.nextLine();

                System.out.print("Enter customer age: ");
                int age = scanner.nextInt();
                scanner.nextLine();

                system.addCustomer(new Customer(customerId, name, age));

            } else if (choice == 2) {
                System.out.print("Enter policy ID: ");
                int policyId = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter policy type (Auto/Home/Life): ");
                String policyType = scanner.nextLine();

                System.out.print("Enter customer ID: ");
                int customerId = scanner.nextInt();
                scanner.nextLine();

                system.addPolicy(policyId, policyType, customerId);

            } else if (choice == 3) {
                System.out.print("Enter policy ID to cancel: ");
                int policyId = scanner.nextInt();
                scanner.nextLine();

                system.cancelPolicy(policyId);

            } else if (choice == 4) {
                system.displayAllCustomers();

            } else if (choice == 5) {
                system.displayAllPolicies();

            } else if (choice == 6) {
                system.displayActivePolicies();

            } else if (choice == 7) {
                System.out.print("Enter customer ID: ");
                int customerId = scanner.nextInt();
                scanner.nextLine();

                system.searchPoliciesByCustomerId(customerId);

            } else if (choice == 8) {
                System.out.println("Exiting program.");
                break;

            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}