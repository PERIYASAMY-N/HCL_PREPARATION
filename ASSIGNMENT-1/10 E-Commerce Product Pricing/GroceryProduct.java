

public class GroceryProduct extends Product
{

    public GroceryProduct(int id,String name,double price) {
        super(id, name, price);
    }
     public double calculateDiscount()
    {
        return (getPrice()*5)/100;
    }
    
    
}
