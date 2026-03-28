import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the department name:");
        String departmentName = sc.next();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("MM/yyyy");

        System.out.println("Enter worker data:");

        System.out.println("Name:");
        String name = sc.next();

        System.out.println("Level:");
        WorkerLevel level = WorkerLevel.valueOf(sc.next().toUpperCase());

        System.out.println("Base salary:");
        Double baseSalary = sc.nextDouble();

        System.out.println("How many contracts do this worker?:");
        int contractsAmount = sc.nextInt();

        Worker worker = new Worker(name, level, baseSalary);
        worker.setDepartment(departmentName);

        for (int i=0; i<contractsAmount; i++) {
            System.out.println("Data for the " + (i+1) + "° contract:");

            System.out.println("Date (DD/MM/YYYY)");
            String dateString = sc.next();
            LocalDate date = LocalDate.parse(dateString, formatter);

            System.out.println("Value per hour:");
            Double valuePerHour = sc.nextDouble();

            System.out.println("Duration (hours)");
            int duration = sc.nextInt();

            HourContract contract = new HourContract(date, valuePerHour, duration);
            worker.addContract(contract);
        }

        System.out.println("Enter month and year to calculate income (MM/YYYY):");
        String dateIncomeString = sc.next();
        YearMonth dateIncome = YearMonth.parse(dateIncomeString, formatter2);

        Double incomeValue = worker.income(dateIncome.getYear(), dateIncome.getMonthValue());

        System.out.println(
                "Name: " + worker.getName() +
                "\nDepartment: " + worker.getDepartment() +
                "\nIncome for " + dateIncome.getMonthValue() + "/" + dateIncome.getYear() +
                ": " + incomeValue
        );

        sc.close();
    }
}