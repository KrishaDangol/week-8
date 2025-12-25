
/**
 * Write a description of class Employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
 public class employee
{
    private double basicSalary;

    public employee(double basicSalary) {
        this.basicSalary = basicSalary;
    }
    
    public double GrossSalary() {
        return basicSalary + (0.20 * basicSalary);
    }

    public double getBasicSalary() {
        return basicSalary;
    }
}

