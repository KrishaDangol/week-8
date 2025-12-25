
/**
 * Write a description of class Employeemain here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class employeemain
{
    public static void main(String[] args) {
        employee emp = new employee(30000);
        
        System.out.println("Basic Salary: " + emp.getBasicSalary());
        System.out.println("Gross Salary: " + emp.GrossSalary());
    }
}