
public class ElectronicsProduct extends Product
{
     public ElectronicsProduct(int id,String name,double price) {
        super(id, name, price);
    }
     public double calculateDiscount()
    {
        return (getPrice()*12)/100;
    }
    
}
