

public class ClothingProduct extends Product
{
     public ClothingProduct(int id,String name,double price) {
        super(id, name, price);
    }
     public double calculateDiscount()
    {
        return (getPrice()*20)/100;
    }
}
