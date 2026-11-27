
public class OutputHandler
{
    public void display(Product obj)
    {
        System.out.println("***** PRODUCT DETAILS *****");

        System.out.println("Product ID : " + obj.getId());

        System.out.println("Product Name : " + obj.getName());

        System.out.println("Product Price : " + obj.getPrice());

        System.out.println("Discount : " + obj.calculateDiscount());

        double finalPrice = obj.getPrice() - obj.calculateDiscount();

        System.out.println("Final Price : " + finalPrice);
    }
}
