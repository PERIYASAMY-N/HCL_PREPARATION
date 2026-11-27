

public class Product 
{
    private int prodId;
    private String prodName;
    private double price;

    Product(int id,String name,double price)
    {
        this.prodId=id;
        this.prodName=name;
        this.price=price;

    }
    public int getId ()
    {
        return prodId;
    }
    public String getName()
    {
        return prodName;
    }
    public double getPrice()
    {
        return price;
    }
    public double calculateDiscount()
    {
        return 0;
    }
    
}
