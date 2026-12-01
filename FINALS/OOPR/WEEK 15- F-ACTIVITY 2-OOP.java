import java.util.ArrayList;

abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow";
    }
}

class AnimalDemo {
    public static void main(String[] args) {
        Animal[] animals = {
            new Dog("Bruno"),
            new Cat("Luna")
        };

        for (Animal a : animals) {
            System.out.println(a.getName() + ": " + a.makeSound());
        }
    }
}

abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle (" + (int)length + " x " + (int)width + ")");
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle (radius " + (int)radius + ")");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Rectangle(5, 4),
            new Circle(3)
        };

        for (Shape s : shapes) {
            System.out.printf("%s: %.2f\n", s.getName(), s.calculateArea());
        }
    }
}

abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}

class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1 = new SalariedEmployee("E101", "Ana", 15000.0);
        HourlyEmployee e2 = new HourlyEmployee("E102", "Ben", 20, 200.0);

        System.out.printf("%s | %s | PHP %,.2f\n", e1.getEmployeeId(), e1.getName(), e1.calculatePay());
        System.out.printf("%s | %s | PHP %,.2f (%.0f hours at PHP %.0f per hour)\n", 
            e2.getEmployeeId(), e2.getName(), e2.calculatePay(), e2.getHoursWorked(), e2.getHourlyRate());
    }
}

abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        this.baseFee = baseFee;
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber);
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public double getExpressSurcharge() {
        return expressSurcharge;
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }
}

class DeliveryDemo {
    public static void main(String[] args) {
        StandardDelivery d1 = new StandardDelivery("D101", 80.0);
        ExpressDelivery d2 = new ExpressDelivery("D102", 80.0, 50.0);

        System.out.printf("%s | Standard | PHP %.2f\n", d1.getTrackingNumber(), d1.calculateFee());
        System.out.printf("%s | Express | PHP %.2f (PHP %.0f base fee plus PHP %.0f surcharge)\n", 
            d2.getTrackingNumber(), d2.calculateFee(), d2.getBaseFee(), d2.getExpressSurcharge());
    }
}

abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        this.quizScore = quizScore;
        this.examScore = examScore;
    }

    public double getQuizScore() {
        return quizScore;
    }

    public double getExamScore() {
        return examScore;
    }

    @Override
    public double calculateGrade() {
        return (quizScore * 0.40) + (examScore * 0.60);
    }
}

class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        this.activityScore = activityScore;
        this.practicalScore = practicalScore;
    }

    public double getActivityScore() {
        return activityScore;
    }

    public double getPracticalScore() {
        return practicalScore;
    }

    @Override
    public double calculateGrade() {
        return (activityScore * 0.50) + (practicalScore * 0.50);
    }
}

class StudentDemo {
    public static void main(String[] args) {
        LectureStudent s1 = new LectureStudent("S101", "Mia", 80.0, 90.0);
        LabStudent s2 = new LabStudent("S102", "Leo", 85.0, 95.0);

        System.out.printf("%s | %s | %.2f (quiz %.0f, exam %.0f)\n", 
            s1.getStudentId(), s1.getName(), s1.calculateGrade(), s1.getQuizScore(), s1.getExamScore());
        System.out.printf("%s | %s | %.2f (activity %.0f, practical %.0f)\n", 
            s2.getStudentId(), s2.getName(), s2.calculateGrade(), s2.getActivityScore(), s2.getPracticalScore());
    }
}

abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        this.plateNumber = plateNumber;
        setRentalDays(rentalDays);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental period below one day.");
        }
        this.rentalDays = rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return getRentalDays() * 1500.0;
    }
}

class Motorcycle extends RentalVehicle {
    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        double cost = getRentalDays() * 600.0;
        if (getRentalDays() >= 3) {
            cost *= 0.90;
        }
        return cost;
    }
}

class Van extends RentalVehicle {
    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return (getRentalDays() * 2000.0) + 500.0;
    }
}

class RentalDemo {
    public static void main(String[] args) {
        RentalVehicle[] vehicles = {
            new Car("CAR1", 3),
            new Motorcycle("MOTO1", 3),
            new Van("VAN1", 3)
        };

        double total = 0;
        System.out.print("Three days each: ");
        System.out.printf("Car PHP %,.2f | Motorcycle PHP %,.2f | Van PHP %,.2f\n", 
            vehicles[0].calculateRentalCost(), vehicles[1].calculateRentalCost(), vehicles[2].calculateRentalCost());

        for (RentalVehicle v : vehicles) {
            total += v.calculateRentalCost();
        }

        System.out.printf("Combined total: PHP %,.2f\n", total);
    }
}

abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        if (balance < 0) {
            throw new IllegalArgumentException("Negative opening balance rejected.");
        }
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Accept only positive deposits.");
        }
        this.balance += amount;
    }

    protected boolean debit(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (this.balance >= amount) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (getBalance() - amount >= 500.0) {
            return debit(amount);
        }
        return false;
    }
}

class CheckingAccount extends BankAccount {
    public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        double totalNeeded = amount + 20.0;
        if (getBalance() >= totalNeeded) {
            return debit(totalNeeded);
        }
        return false;
    }
}

class BankDemo {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("S001", 1000.0);
        CheckingAccount checking = new CheckingAccount("C001", 1000.0);

        savings.withdraw(400.0);
        double s1Balance = savings.getBalance();
        savings.withdraw(200.0);
        double s2Balance = savings.getBalance();

        checking.withdraw(400.0);
        double c1Balance = checking.getBalance();
        checking.withdraw(200.0);
        double c2Balance = checking.getBalance();

        System.out.printf("Savings: PHP %.2f after the first attempt | PHP %.2f after the second (rejected)\n", 
            s1Balance, s2Balance);
        System.out.printf("Checking: PHP %.2f after the first attempt | PHP %.2f after the second\n", 
            c1Balance, c2Balance);
    }
}

abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Reject negative values with IllegalArgumentException.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * 5.0;
    }
}

class Magazine extends LibraryItem {
    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        double fee = getDaysOverdue() * 3.0;
        return fee > 30.0 ? 30.0 : fee;
    }
}

class DVD extends LibraryItem {
    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * 10.0;
    }
}

class LibraryDemo {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();
        items.add(new Book("B101", "Book", 4));
        items.add(new Magazine("M101", "Magazine", 12));
        items.add(new DVD("D101", "DVD", 0));

        double total = 0;
        int countAboveZero = 0;

        System.out.printf("Book (%d days): PHP %.2f | Magazine (%d days): PHP %.2f | DVD (%d days): PHP %.2f\n",
            items.get(0).getDaysOverdue(), items.get(0).calculateLateFee(),
            items.get(1).getDaysOverdue(), items.get(1).calculateLateFee(),
            items.get(2).getDaysOverdue(), items.get(2).calculateLateFee());

        for (LibraryItem item : items) {
            double fee = item.calculateLateFee();
            total += fee;
            if (fee > 0) {
                countAboveZero++;
            }
        }

        System.out.printf("Total: PHP %.2f across %d items\n", total, countAboveZero);
    }
}

abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        this.name = name;
        setUnitPrice(unitPrice);
        setQuantity(quantity);
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Reject negative unit price.");
        }
        this.unitPrice = unitPrice;
    }

    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Reject quantity below one.");
        }
        this.quantity = quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {
    private double discountPercentage;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercentage) {
        super(name, unitPrice, quantity);
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculateSubtotal() {
        double base = getBaseSubtotal();
        return base * (1.0 - (discountPercentage / 100.0));
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int qty = getQuantity();
        double price = getUnitPrice();
        int groups = qty / 3;
        int remainder = qty % 3;
        return (groups * 2 * price) + (remainder * price);
    }
}

class CheckoutDemo {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new RegularProduct("Regular", 100.0, 2));
        products.add(new DiscountedProduct("Discounted", 200.0, 3, 10.0));
        products.add(new BundleProduct("Bundle", 50.0, 7));

        System.out.printf("Regular (2 x PHP 100): PHP %.2f | Discounted (3 x PHP 200, 10%% off): PHP %.2f\n",
            products.get(0).calculateSubtotal(), products.get(1).calculateSubtotal());

        double grandTotal = 0;
        for (Product p : products) {
            grandTotal += p.calculateSubtotal();
        }

        System.out.printf("Bundle (7 x PHP 50): PHP %.2f | Grand total: PHP %.2f\n",
            products.get(2).calculateSubtotal(), grandTotal);
    }
}

abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double kWhUsage;

    public ElectricityAccount(String accountNumber, String accountHolder, double kWhUsage) {
        super(accountNumber, accountHolder);
        if (kWhUsage < 0) {
            throw new IllegalArgumentException("Reject negative usage.");
        }
        this.kWhUsage = kWhUsage;
    }

    public double getkWhUsage() {
        return kWhUsage;
    }

    @Override
    public double calculateBill() {
        if (kWhUsage <= 100) {
            return kWhUsage * 10.0;
        } else {
            return (100 * 10.0) + ((kWhUsage - 100) * 15.0);
        }
    }
}

class WaterAccount extends UtilityAccount {
    private double cubicMetersUsage;

    public WaterAccount(String accountNumber, String accountHolder, double cubicMetersUsage) {
        super(accountNumber, accountHolder);
        if (cubicMetersUsage < 0) {
            throw new IllegalArgumentException("Reject negative usage.");
        }
        this.cubicMetersUsage = cubicMetersUsage;
    }

    public double getCubicMetersUsage() {
        return cubicMetersUsage;
    }

    @Override
    public double calculateBill() {
        if (cubicMetersUsage <= 10) {
            return cubicMetersUsage * 20.0;
        } else {
            return (10 * 20.0) + ((cubicMetersUsage - 10) * 35.0);
        }
    }
}

class InternetAccount extends UtilityAccount {
    private double gbUsage;

    public InternetAccount(String accountNumber, String accountHolder, double gbUsage) {
        super(accountNumber, accountHolder);
        if (gbUsage < 0) {
            throw new IllegalArgumentException("Reject negative usage.");
        }
        this.gbUsage = gbUsage;
    }

    public double getGbUsage() {
        return gbUsage;
    }

    @Override
    public double calculateBill() {
        double bill = 999.0;
        if (gbUsage > 100) {
            bill += (gbUsage - 100) * 10.0;
        }
        return bill;
    }
}

class UtilityBillingDemo {
    public static void main(String[] args) {
        UtilityAccount[] accounts = {
            new ElectricityAccount("E1", "User", 120),
            new WaterAccount("W1", "User", 15),
            new InternetAccount("I1", "User", 120)
        };

        double maxBill = accounts[0].calculateBill();
        String highestName = "Electricity";

        if (accounts[1].calculateBill() > maxBill) {
            maxBill = accounts[1].calculateBill();
            highestName = "Water";
        }
        if (accounts[2].calculateBill() > maxBill) {
            maxBill = accounts[2].calculateBill();
            highestName = "Internet";
        }

        System.out.printf("Electricity (120 kWh): PHP %,.2f | Water (15 m3): PHP %,.2f\n",
            accounts[0].calculateBill(), accounts[1].calculateBill());
        System.out.printf("Internet (120 GB): PHP %,.2f | Highest bill: %s, PHP %,.2f\n",
            accounts[2].calculateBill(), highestName, maxBill);
    }
}
