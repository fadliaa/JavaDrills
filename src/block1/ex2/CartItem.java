package block1.ex2;

public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
    public long subtotalCents(){
        return product.getUnitPriceCents() * quantity;
    }
    public CartItem withQuantity(int newQuantity){
        CartItem newCart = new CartItem(product, newQuantity);
        newCart.quantity = newQuantity;
        return newCart;
    }
    public String summary(){
        return quantity+"x "+product.getName()+" = " + PricingUtils.formatCents(subtotalCents());
    }
}
