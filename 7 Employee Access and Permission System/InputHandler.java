import java.util.Scanner;

public class InputHandler extends InputValidation
{
    Scanner scan;
    InputHandler (Scanner scan)
    {
        this.scan=scan;
    }
    public void start()
    {
        System.out.println("Enter your roleType");
        int roleType=scan.nextInt();


        InputValidation.checkRole(roleType);

        System.out.println("Enter your required level");
        int level=scan.nextInt();

        InputValidation.checkLevel(level);

        AccessControl obj=null;
        switch(roleType)
        {
            case 1:
                obj=new Manager();
                break;

            case 2:
                obj=new Developer();
                break;

            case 3:
                obj=new Administator();
                break;

            default:
                System.out.println("Your input is not defined in the particular case");
        }

        OutputHandler output =new OutputHandler( level);

        output.display(obj);
        

    }
    
}
