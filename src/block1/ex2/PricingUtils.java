package block1.ex2;

public class PricingUtils {
    public static long applyDiscountCents(long totalCents, int discountPercent){
        return totalCents - (discountPercent*totalCents)/100;
    }
    public static String formatCents( long cents){
        long euros = cents/100;
        long rest =  cents % 100;
        return String.format("%d.%02d EUR", euros, rest);
    }
    public static void tryReplaceItem(CartItem item){
        item = new CartItem(new Product("FREE", "Promo", 0),1);
    }
}
