
/**
 * Write a description of class shoppingcartmain here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class shoppingcartmain
{
    public static void main(String[] args) {
        shoppingcart cart = new shoppingcart("Earpods", 1500.0, 2);
        cart.displayCart();

        cart.setQuantity(3);
        System.out.println("Updated Quantity: " + cart.getQuantity());

        System.out.println("Updated Total Price: " + cart.calculateTotal());
        
        double discountedTotal = cart.calculateDiscountedTotal(10);
        System.out.println("Total Price after 10% Discount: " + discountedTotal);
    }
}