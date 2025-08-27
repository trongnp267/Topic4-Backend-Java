package sales.client;

import sales.dao.CustomerDao;
import sales.entities.Customer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class SalesManagement {
    private static Scanner sc;
    private CustomerDao customerDao;
    private CustomerForm customerForm;

    static final String GET_ALL_CUSTOMERS = "1";
    static final String ADD_NEW_CUSTOMER = "2";
    static final String UPDATE_CUSTOMER = "3";
    static final String REMOVE_CUSTOMER = "4";
    static final String QUIT = "0";

    private void initialize() throws SQLException {
        sc = new Scanner(System.in);
        Connection conn = getConnection();

        customerForm = new CustomerForm(sc);
        customerDao = new CustomerDao(conn);
    }

    private static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/sales";

            return DriverManager.getConnection(url, "root", "qwertyuiopTrong123");
        } catch (ClassNotFoundException | SQLException e) {
            throw new SQLException("Can not open connection" + e.getMessage());
        }

    }

    public SalesManagement() throws SQLException {
        initialize();
    }

    private static void createMenu() {
        System.out.println("1. Get all customers");
        System.out.println("2. Add new customer");
        System.out.println("3. Change customer information");
        System.out.println("4. Remove an customer");
        System.out.println("0. Quit");
        System.out.println("Enter your choice : ");
    }

    public static void main(String[] args) {
        String choice = "";
        SalesManagement salesManagement = null;
        do {
            try {
                salesManagement = new SalesManagement();
                createMenu();
                choice = sc.nextLine();

                switch (choice) {
                    case GET_ALL_CUSTOMERS:
                        salesManagement.displayAllCustomer();
                        break;
                    case ADD_NEW_CUSTOMER:
                        salesManagement.addCustomer();
                        break;
                    case UPDATE_CUSTOMER:
                        salesManagement.updateCustomer();
                        break;
                    case REMOVE_CUSTOMER:
                        salesManagement.removeCustomer();
                        break;
                    default:
                        if (!QUIT.equals(choice)) {
                            System.out.println("Wrong choice");
                        }
                }

                salesManagement.customerDao.getConnection().close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (!QUIT.equals(choice));
    }

    private void displayAllCustomer() throws SQLException {
        ArrayList<Customer> customers = customerDao.selectAll();

        if (customers == null || customers.isEmpty()) {
            System.out.println("No customers found");
            return;
        }

        customers.stream().forEach(System.out::println);
    }

    private void addCustomer() throws SQLException {
        Customer customer = customerForm.getCustomer();

        if (customerDao.insert(customer)) {
            System.out.println("Successful");
        } else {
            System.out.println("Unsuccessful");
        }
    }

    private void updateCustomer() throws SQLException {
        int id = customerForm.getId();
        Customer customer = customerForm.getCustomer();

        if (customerDao.update(id, customer)) {
            System.out.println("Successful");
        } else {
            System.out.println("Unsuccessful");
        }
    }

    private void removeCustomer() throws SQLException {
        int id = customerForm.getId();

        if (customerDao.delete(id)) {
            System.out.println("Successful");
        } else {
            System.out.println("Unsuccessful");
        }
    }
}
