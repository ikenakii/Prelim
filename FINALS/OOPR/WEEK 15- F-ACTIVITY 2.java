import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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
    public static void run(Scanner scanner) {
        String dogName = InputHelper.readNonEmpty(scanner, "Enter Dog name: ");
        String catName = InputHelper.readNonEmpty(scanner, "Enter Cat name: ");
        Animal dog = new Dog(dogName);
        Animal cat = new Cat(catName);
        System.out.println(dog.getName() + ": " + dog.makeSound());
        System.out.println(cat.getName() + ": " + cat.makeSound());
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

    public Rectangle(String name, double length, double width) {
        super(name);
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class ShapeDemo {
    public static void run(Scanner scanner) {
        double length = InputHelper.readPositiveDouble(scanner, "Enter Rectangle length: ");
        double width = InputHelper.readPositiveDouble(scanner, "Enter Rectangle width: ");
        double radius = InputHelper.readPositiveDouble(scanner, "Enter Circle radius: ");

        Shape rectangle = new Rectangle("Rectangle (" + length + " x " + width + ")", length, width);
        Shape circle = new Circle("Circle (radius " + radius + ")", radius);

        System.out.printf("%s: %.2f%n", rectangle.getName(), rectangle.calculateArea());
        System.out.printf("%s: %.2f%n", circle.getName(), circle.calculateArea());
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

    public double getFixedPay() {
        return fixedPay;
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
    public static void run(Scanner scanner) {
        String sId = InputHelper.readNonEmpty(scanner, "Enter Salaried Employee ID: ");
        String sName = InputHelper.readNonEmpty(scanner, "Enter Salaried Employee name: ");
        double fixedPay = InputHelper.readNonNegativeDouble(scanner, "Enter fixed pay: ");

        String hId = InputHelper.readNonEmpty(scanner, "Enter Hourly Employee ID: ");
        String hName = InputHelper.readNonEmpty(scanner, "Enter Hourly Employee name: ");
        double hours = InputHelper.readNonNegativeDouble(scanner, "Enter hours worked: ");
        double rate = InputHelper.readNonNegativeDouble(scanner, "Enter hourly rate: ");

        Employee emp1 = new SalariedEmployee(sId, sName, fixedPay);
        Employee emp2 = new HourlyEmployee(hId, hName, hours, rate);

        System.out.printf("%s | %s | PHP %,.2f%n", emp1.getEmployeeId(), emp1.getName(), emp1.calculatePay());
        HourlyEmployee hEmp = (HourlyEmployee) emp2;
        System.out.printf("%s | %s | PHP %,.2f (%.2f hours at PHP %,.2f per hour)%n",
                emp2.getEmployeeId(), emp2.getName(), emp2.calculatePay(), hEmp.getHoursWorked(), hEmp.getHourlyRate());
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

    public double getBaseFee() {
        return baseFee;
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
    public static void run(Scanner scanner) {
        String stdTrack = InputHelper.readNonEmpty(scanner, "Enter Standard delivery tracking number: ");
        double stdBase = InputHelper.readNonNegativeDouble(scanner, "Enter Standard base fee: ");

        String expTrack = InputHelper.readNonEmpty(scanner, "Enter Express delivery tracking number: ");
        double expBase = InputHelper.readNonNegativeDouble(scanner, "Enter Express base fee: ");
        double surcharge = InputHelper.readNonNegativeDouble(scanner, "Enter Express surcharge: ");

        Delivery d1 = new StandardDelivery(stdTrack, stdBase);
        Delivery d2 = new ExpressDelivery(expTrack, expBase, surcharge);

        System.out.printf("%s | Standard | PHP %,.2f%n", d1.getTrackingNumber(), d1.calculateFee());
        ExpressDelivery ed = (ExpressDelivery) d2;
        System.out.printf("%s | Express | PHP %,.2f (PHP %,.2f base fee plus PHP %,.2f surcharge)%n",
                d2.getTrackingNumber(), d2.calculateFee(), ed.getBaseFee(), ed.getExpressSurcharge());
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
    public static void run(Scanner scanner) {
        String lId = InputHelper.readNonEmpty(scanner, "Enter Lecture Student ID: ");
        String lName = InputHelper.readNonEmpty(scanner, "Enter Lecture Student name: ");
        double quiz = InputHelper.readScoreInRange(scanner, "Enter quiz score (0-100): ", 0, 100);
        double exam = InputHelper.readScoreInRange(scanner, "Enter exam score (0-100): ", 0, 100);

        String labId = InputHelper.readNonEmpty(scanner, "Enter Lab Student ID: ");
        String labName = InputHelper.readNonEmpty(scanner, "Enter Lab Student name: ");
        double activity = InputHelper.readScoreInRange(scanner, "Enter activity score (0-100): ", 0, 100);
        double practical = InputHelper.readScoreInRange(scanner, "Enter practical score (0-100): ", 0, 100);

        Student s1 = new LectureStudent(lId, lName, quiz, exam);
        Student s2 = new LabStudent(labId, labName, activity, practical);

        LectureStudent ls = (LectureStudent) s1;
        System.out.printf("%s | %s | %.2f (quiz %.2f, exam %.2f)%n",
                s1.getStudentId(), s1.getName(), s1.calculateGrade(), ls.getQuizScore(), ls.getExamScore());
        LabStudent labs = (LabStudent) s2;
        System.out.printf("%s | %s | %.2f (activity %.2f, practical %.2f)%n",
                s2.getStudentId(), s2.getName(), s2.calculateGrade(), labs.getActivityScore(), labs.getPracticalScore());
    }
}

abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental days must be at least 1.");
        }
        this.plateNumber = plateNumber;
        this.rentalDays = rentalDays;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private double dailyRate = 1500.0;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return dailyRate * getRentalDays();
    }
}

class Motorcycle extends RentalVehicle {
    private double dailyRate = 600.0;
    private double discountRate = 0.10;
    private int discountMinDays = 3;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        double total = dailyRate * getRentalDays();
        if (getRentalDays() >= discountMinDays) {
            total -= total * discountRate;
        }
        return total;
    }
}

class Van extends RentalVehicle {
    private double dailyRate = 2000.0;
    private double cleaningFee = 500.0;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return (dailyRate * getRentalDays()) + cleaningFee;
    }
}

class RentalDemo {
    public static void run(Scanner scanner) {
        String carPlate = InputHelper.readNonEmpty(scanner, "Enter Car plate number: ");
        int carDays = InputHelper.readMinInt(scanner, "Enter Car rental days (at least 1): ", 1);

        String motPlate = InputHelper.readNonEmpty(scanner, "Enter Motorcycle plate number: ");
        int motDays = InputHelper.readMinInt(scanner, "Enter Motorcycle rental days (at least 1): ", 1);

        String vanPlate = InputHelper.readNonEmpty(scanner, "Enter Van plate number: ");
        int vanDays = InputHelper.readMinInt(scanner, "Enter Van rental days (at least 1): ", 1);

        RentalVehicle[] vehicles = {
            new Car(carPlate, carDays),
            new Motorcycle(motPlate, motDays),
            new Van(vanPlate, vanDays)
        };

        double combinedTotal = 0.0;
        for (RentalVehicle v : vehicles) {
            double cost = v.calculateRentalCost();
            combinedTotal += cost;
            System.out.printf("%s (%d days): PHP %,.2f%n", v.getPlateNumber(), v.getRentalDays(), cost);
        }
        System.out.printf("Combined total: PHP %,.2f%n", combinedTotal);
    }
}

abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    protected void debit(double amount) {
        balance -= amount;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 500.0;

    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || (getBalance() - amount) < MIN_BALANCE) {
            return false;
        }
        debit(amount);
        return true;
    }
}

class CheckingAccount extends BankAccount {
    private static final double WITHDRAWAL_FEE = 20.0;

    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        double totalDeduction = amount + WITHDRAWAL_FEE;
        if (amount <= 0 || getBalance() < totalDeduction) {
            return false;
        }
        debit(totalDeduction);
        return true;
    }
}

class BankDemo {
    public static void run(Scanner scanner) {
        String savAccNo = InputHelper.readNonEmpty(scanner, "Enter Savings account number: ");
        double savOpen = InputHelper.readNonNegativeDouble(scanner, "Enter Savings opening balance: ");

        String chkAccNo = InputHelper.readNonEmpty(scanner, "Enter Checking account number: ");
        double chkOpen = InputHelper.readNonNegativeDouble(scanner, "Enter Checking opening balance: ");

        double firstAmount = InputHelper.readAnyDouble(scanner, "Enter first withdrawal amount: ");
        double secondAmount = InputHelper.readAnyDouble(scanner, "Enter second withdrawal amount: ");

        BankAccount[] accounts = {
            new SavingsAccount(savAccNo, savOpen),
            new CheckingAccount(chkAccNo, chkOpen)
        };

        boolean savFirst = accounts[0].withdraw(firstAmount);
        double savAfterFirst = accounts[0].getBalance();
        boolean savSecond = accounts[0].withdraw(secondAmount);
        double savAfterSecond = accounts[0].getBalance();

        boolean chkFirst = accounts[1].withdraw(firstAmount);
        double chkAfterFirst = accounts[1].getBalance();
        boolean chkSecond = accounts[1].withdraw(secondAmount);
        double chkAfterSecond = accounts[1].getBalance();

        System.out.printf("Savings: PHP %,.2f after the first attempt%s | PHP %,.2f after the second%s%n",
                savAfterFirst, savFirst ? "" : " (rejected)",
                savAfterSecond, savSecond ? "" : " (rejected)");
        System.out.printf("Checking: PHP %,.2f after the first attempt%s | PHP %,.2f after the second%s%n",
                chkAfterFirst, chkFirst ? "" : " (rejected)",
                chkAfterSecond, chkSecond ? "" : " (rejected)");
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
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    private static final double RATE_PER_DAY = 5.0;

    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * RATE_PER_DAY;
    }
}

class Magazine extends LibraryItem {
    private static final double RATE_PER_DAY = 3.0;
    private static final double MAX_FEE = 30.0;

    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        double fee = getDaysOverdue() * RATE_PER_DAY;
        return Math.min(fee, MAX_FEE);
    }
}

class DVD extends LibraryItem {
    private static final double RATE_PER_DAY = 10.0;

    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * RATE_PER_DAY;
    }
}

class LibraryDemo {
    public static void run(Scanner scanner) {
        String bId = InputHelper.readNonEmpty(scanner, "Enter Book ID: ");
        String bTitle = InputHelper.readNonEmpty(scanner, "Enter Book title: ");
        int bDays = InputHelper.readMinInt(scanner, "Enter Book days overdue (0 or more): ", 0);

        String mId = InputHelper.readNonEmpty(scanner, "Enter Magazine ID: ");
        String mTitle = InputHelper.readNonEmpty(scanner, "Enter Magazine title: ");
        int mDays = InputHelper.readMinInt(scanner, "Enter Magazine days overdue (0 or more): ", 0);

        String dId = InputHelper.readNonEmpty(scanner, "Enter DVD ID: ");
        String dTitle = InputHelper.readNonEmpty(scanner, "Enter DVD title: ");
        int dDays = InputHelper.readMinInt(scanner, "Enter DVD days overdue (0 or more): ", 0);

        List<LibraryItem> items = new ArrayList<>();
        items.add(new Book(bId, bTitle, bDays));
        items.add(new Magazine(mId, mTitle, mDays));
        items.add(new DVD(dId, dTitle, dDays));

        double totalFees = 0.0;
        int itemsWithFee = 0;

        for (LibraryItem item : items) {
            double fee = item.calculateLateFee();
            totalFees += fee;
            if (fee > 0) {
                itemsWithFee++;
            }
            System.out.printf("%s (%d days): PHP %,.2f%n", item.getTitle(), item.getDaysOverdue(), fee);
        }
        System.out.printf("Total: PHP %,.2f across %d items%n", totalFees, itemsWithFee);
    }
}

abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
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
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal() * (1.0 - (discountPercent / 100.0));
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int groupsOfThree = getQuantity() / 3;
        int remaining = getQuantity() % 3;
        return ((groupsOfThree * 2) + remaining) * getUnitPrice();
    }
}

class CheckoutDemo {
    public static void run(Scanner scanner) {
        String regName = InputHelper.readNonEmpty(scanner, "Enter Regular product name: ");
        double regPrice = InputHelper.readNonNegativeDouble(scanner, "Enter Regular unit price: ");
        int regQty = InputHelper.readMinInt(scanner, "Enter Regular quantity (at least 1): ", 1);

        String discName = InputHelper.readNonEmpty(scanner, "Enter Discounted product name: ");
        double discPrice = InputHelper.readNonNegativeDouble(scanner, "Enter Discounted unit price: ");
        int discQty = InputHelper.readMinInt(scanner, "Enter Discounted quantity (at least 1): ", 1);
        double discPercent = InputHelper.readScoreInRange(scanner, "Enter discount percent (0-100): ", 0, 100);

        String bunName = InputHelper.readNonEmpty(scanner, "Enter Bundle product name: ");
        double bunPrice = InputHelper.readNonNegativeDouble(scanner, "Enter Bundle unit price: ");
        int bunQty = InputHelper.readMinInt(scanner, "Enter Bundle quantity (at least 1): ", 1);

        List<Product> cart = new ArrayList<>();
        cart.add(new RegularProduct(regName, regPrice, regQty));
        cart.add(new DiscountedProduct(discName, discPrice, discQty, discPercent));
        cart.add(new BundleProduct(bunName, bunPrice, bunQty));

        double grandTotal = 0.0;
        for (Product p : cart) {
            double sub = p.calculateSubtotal();
            grandTotal += sub;
            System.out.printf("%s (x%d): PHP %,.2f%n", p.getName(), p.getQuantity(), sub);
        }
        System.out.printf("Grand total: PHP %,.2f%n", grandTotal);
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
    private double usageKwh;

    public ElectricityAccount(String accountNumber, String accountHolder, double usageKwh) {
        super(accountNumber, accountHolder);
        if (usageKwh < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.usageKwh = usageKwh;
    }

    public double getUsageKwh() {
        return usageKwh;
    }

    @Override
    public double calculateBill() {
        if (usageKwh <= 100) {
            return usageKwh * 10.0;
        }
        return (100 * 10.0) + ((usageKwh - 100) * 15.0);
    }
}

class WaterAccount extends UtilityAccount {
    private double usageCubicMeters;

    public WaterAccount(String accountNumber, String accountHolder, double usageCubicMeters) {
        super(accountNumber, accountHolder);
        if (usageCubicMeters < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.usageCubicMeters = usageCubicMeters;
    }

    public double getUsageCubicMeters() {
        return usageCubicMeters;
    }

    @Override
    public double calculateBill() {
        if (usageCubicMeters <= 10) {
            return usageCubicMeters * 20.0;
        }
        return (10 * 20.0) + ((usageCubicMeters - 10) * 35.0);
    }
}

class InternetAccount extends UtilityAccount {
    private double usageGb;

    public InternetAccount(String accountNumber, String accountHolder, double usageGb) {
        super(accountNumber, accountHolder);
        if (usageGb < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.usageGb = usageGb;
    }

    public double getUsageGb() {
        return usageGb;
    }

    @Override
    public double calculateBill() {
        double bill = 999.0;
        if (usageGb > 100) {
            bill += (usageGb - 100) * 10.0;
        }
        return bill;
    }
}

class UtilityBillingDemo {
    public static void run(Scanner scanner) {
        String eAccNo = InputHelper.readNonEmpty(scanner, "Enter Electricity account number: ");
        String eHolder = InputHelper.readNonEmpty(scanner, "Enter Electricity account holder: ");
        double kwh = InputHelper.readNonNegativeDouble(scanner, "Enter Electricity usage (kWh): ");

        String wAccNo = InputHelper.readNonEmpty(scanner, "Enter Water account number: ");
        String wHolder = InputHelper.readNonEmpty(scanner, "Enter Water account holder: ");
        double m3 = InputHelper.readNonNegativeDouble(scanner, "Enter Water usage (m3): ");

        String iAccNo = InputHelper.readNonEmpty(scanner, "Enter Internet account number: ");
        String iHolder = InputHelper.readNonEmpty(scanner, "Enter Internet account holder: ");
        double gb = InputHelper.readNonNegativeDouble(scanner, "Enter Internet usage (GB): ");

        UtilityAccount[] accounts = {
            new ElectricityAccount(eAccNo, eHolder, kwh),
            new WaterAccount(wAccNo, wHolder, m3),
            new InternetAccount(iAccNo, iHolder, gb)
        };

        UtilityAccount highestAccount = accounts[0];
        double highestBill = accounts[0].calculateBill();

        for (UtilityAccount acc : accounts) {
            double bill = acc.calculateBill();
            String label = acc instanceof ElectricityAccount ? "Electricity"
                    : acc instanceof WaterAccount ? "Water" : "Internet";
            System.out.printf("%s (%s): PHP %,.2f%n", label, acc.getAccountNumber(), bill);
            if (bill > highestBill) {
                highestBill = bill;
                highestAccount = acc;
            }
        }

        String highestLabel = highestAccount instanceof ElectricityAccount ? "Electricity"
                : highestAccount instanceof WaterAccount ? "Water" : "Internet";
        System.out.printf("Highest bill: %s, PHP %,.2f%n", highestLabel, highestBill);
    }
}

class InputHelper {
    public static String readNonEmpty(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return "";
            }
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Invalid input. Please enter a non-empty value.");
        }
    }

    public static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return min;
            }
            String token = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(token);
                if (val >= min && val <= max) {
                    return val;
                }
                System.out.println("Invalid input. Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public static int readMinInt(Scanner scanner, String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return min;
            }
            String token = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(token);
                if (val >= min) {
                    return val;
                }
                System.out.println("Invalid input. Please enter an integer of at least " + min + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return 1.0;
            }
            String token = scanner.nextLine().trim();
            try {
                double val = Double.parseDouble(token);
                if (val > 0) {
                    return val;
                }
                System.out.println("Invalid input. Please enter a number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return 0.0;
            }
            String token = scanner.nextLine().trim();
            try {
                double val = Double.parseDouble(token);
                if (val >= 0) {
                    return val;
                }
                System.out.println("Invalid input. Please enter 0 or a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static double readScoreInRange(Scanner scanner, String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return min;
            }
            String token = scanner.nextLine().trim();
            try {
                double val = Double.parseDouble(token);
                if (val >= min && val <= max) {
                    return val;
                }
                System.out.println("Invalid input. Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static double readAnyDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return 0.0;
            }
            String token = scanner.nextLine().trim();
            try {
                return Double.parseDouble(token);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static boolean readYesNo(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return false;
            }
            String token = scanner.nextLine().trim().toLowerCase();
            if (token.equals("y") || token.equals("yes")) {
                return true;
            }
            if (token.equals("n") || token.equals("no")) {
                return false;
            }
            System.out.println("Invalid input. Please enter y or n.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        while (keepRunning) {
            System.out.println("\n=== WEEK 15 OOP PROGRAMS ===");
            System.out.println("1. Animal Sound Simulator");
            System.out.println("2. Area Calculator");
            System.out.println("3. Employee Pay Calculator");
            System.out.println("4. Delivery Fee Calculator");
            System.out.println("5. Student Grade Calculator");
            System.out.println("6. Vehicle Rental Billing System");
            System.out.println("7. Bank Account Withdrawal Simulator");
            System.out.println("8. Library Late Fee System");
            System.out.println("9. Online Store Checkout System");
            System.out.println("10. Campus Utility Billing System");

            int choice = InputHelper.readIntInRange(scanner, "Choose a program to run (1-10): ", 1, 10);

            switch (choice) {
                case 1:
                    AnimalDemo.run(scanner);
                    break;
                case 2:
                    ShapeDemo.run(scanner);
                    break;
                case 3:
                    EmployeeDemo.run(scanner);
                    break;
                case 4:
                    DeliveryDemo.run(scanner);
                    break;
                case 5:
                    StudentDemo.run(scanner);
                    break;
                case 6:
                    RentalDemo.run(scanner);
                    break;
                case 7:
                    BankDemo.run(scanner);
                    break;
                case 8:
                    LibraryDemo.run(scanner);
                    break;
                case 9:
                    CheckoutDemo.run(scanner);
                    break;
                case 10:
                    UtilityBillingDemo.run(scanner);
                    break;
                default:
                    break;
            }

            keepRunning = InputHelper.readYesNo(scanner, "Run another program? (y/n): ");
        }

        scanner.close();
    }
}