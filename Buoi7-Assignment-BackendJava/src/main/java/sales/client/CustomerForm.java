package sales.client;

import sales.entities.Customer;

import java.util.Scanner;

public class CustomerForm {
    private final Scanner sc;

    public CustomerForm(Scanner sc) {
        this.sc = sc;
    }

    public int getId() {
        int id;

        System.out.println("Enter ID: ");
        id = Integer.parseInt(sc.nextLine());

        return id;
    }

    public Customer getCustomer() {
        Customer customer = new Customer();

        System.out.println("Enter customer name: ");
        customer.setName(sc.nextLine());

        System.out.println("Enter customer contact: ");
        customer.setContact(sc.nextLine());

        System.out.println("Enter customer address: ");
        customer.setAddress(sc.nextLine());

        System.out.println("Enter customer city: ");
        customer.setCity(sc.nextLine());

        System.out.println("Enter customer postal code: ");
        customer.setPostCode(sc.nextLine());

        System.out.println("Enter customer country: ");
        customer.setCountry(sc.nextLine());

        return customer;
    }
}
