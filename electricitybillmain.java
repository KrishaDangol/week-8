
/**
 * Write a description of class electricitybillmain here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class electricitybillmain
{
    public static void main(String[] args) {
        electricitybill bill = new electricitybill("krisha dangol", 150);
        // Display bill details
        System.out.println("Consumer Name: krisha dangol ");
        System.out.println("Units Consumed: " + bill.getUnitsConsumed());
        System.out.println("Total Bill Amount: " + bill.calculateBill());
    }
}