
/**
 * Write a description of class electricitybill here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class electricitybill
{ 
    private String consumerName;
    private int unitsConsumed;
   
    public electricitybill(String consumerName, int unitsConsumed) {
        this.consumerName = consumerName;
        this.unitsConsumed = unitsConsumed;
    }

    public void setUnitsConsumed(int unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }
 
    public int getUnitsConsumed() {
        return unitsConsumed;
    }
 
    public double calculateBill() {
        double billAmount;

        if (unitsConsumed <= 100) {
            billAmount = unitsConsumed * 5;
        } else {
            billAmount = (100 * 5) + ((unitsConsumed - 100) * 8);
        }

        return billAmount;
    }
}
