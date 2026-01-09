package dayFourr;
import java.util.ArrayList;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {


        Car car1 = new Car();

        Car car2 = new Car("Toyota", "Corolla", 2020);
        Car car3 = new Car("BMW", "X5", 2023);


        car1.printDetails();
        car2.printDetails();
        car3.printDetails();

        //     Student s1 = new Student("marwa", -50);
        //  Student s2 = new Student("marwa", 90);
        //    System.out.println(s2.getName() + " grade: " + s2.getGrade());
//              Car1 myCar = new Car("Toyota", 2020);
//               Bike myBike = new Bike("Yamaha", 2022);
//
//               myCar.start();
//            myCar.honk();
//
//         myBike.start();
//          myBike.ringBell();

//        Route route = new Route("marwa", "1234");
//        Route route1 = new Route("Route","oop","dokki");
//        System.out.println("enter your name");
        //       Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();
//        System.out.println("enter your password");
//        String password = sc.nextLine();
        //        sc.close();
//        Login login = new Login(name,password);
//        BankAccount bankAccount = new BankAccount();
//        double result=bankAccount.getBalance();
//        System.out.println("your balance is "+result);
//        bankAccount.setBalance(5000);
//        System.out.println("your balance is "+bankAccount.getBalance());
        //       Dog d1 = new Dog();
        //       d1.eat();
        //      d1.bark();
//        Shape s1 = new Circle();
//        s1.draw();
//        Shape s2=new Square();
//        s2.draw();
//        Vehicls moto=new Moto();
//        moto.start();
//        moto.stop();






                ArrayList<Employee> employees = new ArrayList<>();
                Scanner sc = new Scanner(System.in);

                while (true) {
                    System.out.println(" Employee Management System ");
                    System.out.println("1. Add new employee");
                    System.out.println("2. View all employees");
                    System.out.println("3. View total payroll");
                    System.out.println("4. Exit");
                    System.out.print("Choose option: ");

                    int choice = sc.nextInt();

                    switch (choice) {

                        case 1:
                            System.out.println("1. Manager");
                            System.out.println("2. SalesPerson");
                            System.out.println("3. Intern");
                            System.out.print("Choose type: ");
                            int type = sc.nextInt();

                            System.out.print("Enter ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();

                            if (type == 1) {
                                System.out.print("Enter Base Salary: ");
                                double base = sc.nextDouble();
                                System.out.print("Enter Bonus: ");
                                double bonus = sc.nextDouble();
                                employees.add(new Manager(id, name, base, bonus));

                            } else if (type == 2) {
                                System.out.print("Enter Base Salary: ");
                                double base = sc.nextDouble();
                                System.out.print("Enter Commission: ");
                                double commission = sc.nextDouble();
                                employees.add(new SalesPerson(id, name, base, commission));

                            } else if (type == 3) {
                                employees.add(new Intern(id, name));
                            }

                            System.out.println("Employee added successfully!");
                            break;

                        case 2:
                            for (Employee e : employees) {
                                e.displayInfo();
                                System.out.println("Final Salary: " + e.calculateSalary());

                                // Bonus: instanceof
                                if (e instanceof Manager) {
                                    System.out.println("Role: Manager");
                                } else if (e instanceof SalesPerson) {
                                    System.out.println("Role: SalesPerson");
                                } else if (e instanceof Intern) {
                                    System.out.println("Role: Intern");
                                }
                                System.out.println("--------------------");
                            }
                            break;

                        case 3:
                            double total = 0;
                            for (Employee e : employees) {
                                total += e.calculateSalary();
                            }
                            System.out.println("Total Payroll = " + total);
                            System.out.println("Total Employees = " + Employee.getEmployeeCount());
                            break;

                        case 4:
                            System.out.println("Exiting system...");
                            sc.close();
                            return;

                        default:
                            System.out.println("Invalid choice!");
                    }
                }
            }
        }



