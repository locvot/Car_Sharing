package carsharing;

import carsharing.model.Car;
import carsharing.model.Company;
import carsharing.model.Customer;
import carsharing.service.CarService;
import carsharing.service.CompanyService;
import carsharing.service.CustomerService;
import carsharing.util.DBConnection;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String dbFileName = "carsharing";
        for (int i = 0; i < args.length; i++) {
            if ("-databaseFileName".equals(args[i]) && i + 1 < args.length) {
                dbFileName = args[i + 1];
            }
        }

        DBConnection.initialize(dbFileName);
        CompanyService companyService  = new CompanyService();
        CarService carService = new CarService();
        CustomerService customerService = new CustomerService();
        runMainMenu(companyService, carService, customerService);
    }

    static void runMainMenu(CompanyService companyService, CarService carService, CustomerService customerService) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Log in as a manager");
            System.out.println("2. Log in as a customer");
            System.out.println("3. Create a customer");
            System.out.println("0. Exit");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    runManagerMenu(scanner, companyService, carService);
                    break;
                case "2":
                    chooseCustomerMenu(scanner, customerService, companyService, carService);
                    break;
                case "3":
                    createCustomer(scanner, customerService);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
    static void runManagerMenu(Scanner scanner,CompanyService companyService, CarService carService) {
        while (true) {
            System.out.println("\n1. Company list");
            System.out.println("2. Create a company");
            System.out.println("0. Back");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    chooseCompanyMenu(scanner, companyService, carService);
                    break;
                case "2":
                    createCompany(scanner, companyService);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    static void chooseCompanyMenu(Scanner scanner, CompanyService companyService, CarService carService) {
        List<Company> companies = companyService.getAllCompanies();
        if (companies.isEmpty()) {
            System.out.println("\nThe company list is empty!");
            return;
        }

        System.out.println("\nChose a company");
        int index = 1;
        for (Company company: companies) {
            System.out.printf("%d. %s%n", index++, company.getName());
        }
        System.out.println("0. Back");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice>0 && choice<= companies.size()) {
                Company selectedCompany = companies.get(choice-1);
                runCompanyMenu(scanner, selectedCompany, carService);
            } else if (choice !=0) {
                System.out.println("Invalid company choice");
            }
        } catch (NumberFormatException e){
            System.out.println("Invalid input. Please enter a number");
        }
    }

    static void runCompanyMenu(Scanner scanner, Company company, CarService carService) {
        while (true) {
            System.out.printf("\n'%s' company:\n", company.getName());
            System.out.println("1. Car list");
            System.out.println("2. Create a car");
            System.out.println("0. Back");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    listCars(company, carService);
                    break;
                case "2":
                    createCar(scanner, company, carService);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    static void listCars(Company company, CarService carService) {
        List<Car> cars = carService.getCarsByCompanyId(company.getId());
        if (cars.isEmpty()) {
            System.out.println("\nThe car list is empty!");
        } else {
            System.out.printf("\n'%s' cars:\n", company.getName());
            int index = 1;
            for (Car car : cars) {
                System.out.printf("%d. %s%n", index++, car.getName());
            }
        }
    }

    static void createCar(Scanner scanner, Company company, CarService carService) {
        System.out.println("\nEnter the car name:");
        String carName = scanner.nextLine();
        carService.createCar(carName, company.getId());
    }


    static void createCompany(Scanner scanner,CompanyService companyService) {
        System.out.println("\nEnter the company name:");
        String companyName = scanner.nextLine();
        companyService.createCompany(companyName);
    }

    static void createCustomer(Scanner scanner, CustomerService customerService) {
        System.out.println("\nEnter the customer name:");
        String customerName = scanner.nextLine();
        customerService.createCustomer(customerName);
    }

    static void chooseCustomerMenu(Scanner scanner, CustomerService customerService, CompanyService companyService, CarService carService) {
        List<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("\nThe customer list is empty!");
            return;
        }

        System.out.println("\nChoose a customer:");
        for (int i = 0; i < customers.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, customers.get(i).getName());
        }
        System.out.println("0. Back");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice > 0 && choice <= customers.size()) {
                Customer customer = customers.get(choice - 1);
                runCustomerMenu(scanner, customer, customerService, companyService, carService);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    static void runCustomerMenu(Scanner scanner, Customer customer, CustomerService customerService, CompanyService companyService, CarService carService) {
        while (true) {
            System.out.println("\n1. Rent a car");
            System.out.println("2. Return a rented car");
            System.out.println("3. My rented car");
            System.out.println("0. Back");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    rentCar(scanner, customer, customerService, companyService, carService);
                    // Sau khi thuê xe, cần cập nhật lại thông tin customer
                    customer = customerService.getCustomerById(customer.getId());
                    break;
                case "2":
                    returnCar(customer, customerService);
                    // Tương tự, cập nhật lại thông tin customer
                    customer = customerService.getCustomerById(customer.getId());
                    break;
                case "3":
                    myRentedCar(customer, carService);
                    break;
                case "0":
                    return;
            }
        }
    }

    static void myRentedCar(Customer customer, CarService carService) {
        if (customer.getRentedCarId() == null) {
            System.out.println("\nYou didn't rent a car!");
            return;
        }

        Optional<Car> carOpt = carService.getCarById(customer.getRentedCarId());
        if (carOpt.isPresent()) {
            Optional<Company> companyOpt = carService.getCompanyByCarId(carOpt.get().getId());
            System.out.println("\nYour rented car:");
            System.out.println(carOpt.get().getName());
            System.out.println("Company:");
            companyOpt.ifPresent(company -> System.out.println(company.getName()));
        }
    }

    static void returnCar(Customer customer, CustomerService customerService) {
        if (customer.getRentedCarId() == null) {
            System.out.println("\nYou didn't rent a car!");
            return;
        }
        customerService.returnCar(customer);
        System.out.println("\nYou've returned a rented car!");
    }

    static void rentCar(Scanner scanner, Customer customer, CustomerService customerService, CompanyService companyService, CarService carService) {
        if (customer.getRentedCarId() != null) {
            System.out.println("\nYou've already rented a car!");
            return;
        }

        List<Company> companies = companyService.getAllCompanies();
        if (companies.isEmpty()) {
            System.out.println("\nThe company list is empty!");
            return;
        }

        System.out.println("\nChoose a company:");
        for (int i = 0; i < companies.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, companies.get(i).getName());
        }
        System.out.println("0. Back");

        try {
            int companyChoice = Integer.parseInt(scanner.nextLine());
            if (companyChoice > 0 && companyChoice <= companies.size()) {
                Company selectedCompany = companies.get(companyChoice - 1);
                chooseCarToRent(scanner, customer, customerService, carService, selectedCompany);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    static void chooseCarToRent(Scanner scanner, Customer customer, CustomerService customerService, CarService carService, Company company) {
        List<Car> availableCars = carService.getAvailableCarsByCompanyId(company.getId());
        if (availableCars.isEmpty()) {
            System.out.printf("\nNo available cars in the '%s' company\n", company.getName());
            return;
        }

        System.out.println("\nChoose a car:");
        for (int i = 0; i < availableCars.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, availableCars.get(i).getName());
        }
        System.out.println("0. Back");

        try {
            int carChoice = Integer.parseInt(scanner.nextLine());
            if (carChoice > 0 && carChoice <= availableCars.size()) {
                Car selectedCar = availableCars.get(carChoice - 1);
                customerService.rentCar(customer, selectedCar.getId());
                System.out.printf("\nYou rented '%s'\n", selectedCar.getName());
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
}