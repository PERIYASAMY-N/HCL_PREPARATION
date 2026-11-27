

public class InputValidation 
{
    static boolean checkRole(int val)
    {
        if(val<1||val>3)
        {
            throw new IllegalArgumentException("Enter valid role type");

        }
        else{
            return true;
        }

    }
    static boolean checkLevel(int val)
    {
         if(val<1||val>3)
        {
            throw new IllegalArgumentException("Enter valid role type");

        }
        else{
            return true;
        }
    }

    
}
