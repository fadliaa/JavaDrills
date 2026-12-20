package block1.ex2;

public class Main {
    public static void main(String[] args) {
        Product laptop = new Product("SKU-100", "ThinkPad", 999_95);
        CartItem order1 = new CartItem(laptop, 2);
        CartItem order2 = order1.withQuantity(3);

        System.out.println(order1.summary());  // Expected: 2x ThinkPad = 1999.90 EUR
        System.out.println(order2.summary());  // Expected: 3x ThinkPad = 2999.85 EUR

        laptop.updatePrice(1000_00);
        System.out.println(order1.summary());  // Expected: 2x ThinkPad = 2000.00 EUR
        System.out.println(order2.summary());  // Expected: 3x ThinkPad = 3000.00 EUR

        long discounted = PricingUtils.applyDiscountCents(order1.subtotalCents(), 15);
        System.out.println("After 15% off: " + PricingUtils.formatCents(discounted));
        // Expected: After 15% off: 1700.00 EUR

        PricingUtils.tryReplaceItem(order1);
        System.out.println(order1.summary());  // Expected: 2x ThinkPad = 2000.00 EUR
    }
}
