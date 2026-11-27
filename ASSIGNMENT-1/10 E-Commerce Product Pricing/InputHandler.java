
import java.util.*;

public class InputHandler
{
    Scanner scan;

    public InputHandler(Scanner scan)
    {
        this.scan = scan;
    }

    public void start()
    {
        System.out.println("Enter your product type");
        System.out.println("1. Clothing");
        System.out.println("2. Electronics");
        System.out.println("3. Grocery");

        int type = scan.nextInt();

        System.out.println("Enter Product ID");
        int id = scan.nextInt();

        scan.nextLine(); // Consume newline

        System.out.println("Enter Product Name");
        String name = scan.nextLine();

        System.out.println("Enter Product Price");
        double price = scan.nextDouble();

        Product obj;

        switch(type)
        {
            case 1:
                obj = new ClothingProduct(id, name, price);
                break;

            case 2:
                obj = new ElectronicsProduct(id, name, price);
                break;

            case 3:
                obj = new GroceryProduct(id, name, price);
                break;

            default:
                System.out.println("Invalid Product Type");
                return;
        }

        OutputHandler opt = new OutputHandler();
        opt.display(obj);
    }
}
