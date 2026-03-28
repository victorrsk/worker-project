import java.util.ArrayList;
import java.util.List;

public class Worker {
    private String name;
    private WorkerLevel level;
    private Double baseSalary;

    private Department department;
    private List<HourContract> contracts = new ArrayList<>();

    public Worker(String name, WorkerLevel level, Double baseSalary) {
        this.name = name;
        this.level = level;
        this.baseSalary = baseSalary;
    }

    public void addContract(HourContract contract) {
        contracts.add(contract);
    }

    public void removeContract(HourContract contract) {
        contracts.remove(contract);
    }

    public Double income(Integer year, Integer month) {
        Double incomeSum = 0.0;
        for (HourContract contract : this.contracts) {

            int contractYear = contract.getDate().getYear();
            int contractMonth = contract.getDate().getMonthValue();

            if (year == contractYear && month == contractMonth) {
                incomeSum += contract.totalValue();
            }
        }
        this.baseSalary += incomeSum;

        return this.baseSalary;
    }

    public List<HourContract> getContracts() {
        return contracts;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public WorkerLevel getLevel() {
        return level;
    }

    public void setLevel(WorkerLevel level) {
        this.level = level;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public String getDepartment() {
        return this.department.getDepartment();
    }

    public void setDepartment(String department) {
        this.department = new Department(department);
    }

    @Override
    public String toString() {
        return "\nWorker{" +
                "\nname='" + this.getName() + '\'' +
                "\nlevel=" + this.getLevel() +
                "\nbaseSalary=" + this.getBaseSalary() +
                "\ndepartment=" + this.getDepartment() +
                "\ncontracts=" + this.getContracts() +
                '}';
    }
}
