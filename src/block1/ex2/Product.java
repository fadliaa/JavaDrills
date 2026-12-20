package block1.ex2;

public class Product {
    private String sku;
    private String name;
    private long unitPriceCents;
    public Product(String sku, String name, long unitPriceCents) {
        this.sku = sku;
        this.name = name;
        this.unitPriceCents = unitPriceCents;
    }
    public String getName(){
        return this.name;
    }
    public long getUnitPriceCents(){
        return this.unitPriceCents;
    }
    public void updatePrice(long newPriceCents){
        this.unitPriceCents = newPriceCents;
    }
}
