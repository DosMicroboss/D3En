package D3E2;

public class Permanent implements ISalary{
    @Override
    public double salaryCalculate(double salary) {
        return salary * 1.2;
    }
}
