

public class Manager implements AccessControl
{
     public String getRole()
    {
        return "Manager";
    }
    public  int getAccessLevel()
    {
        return 1;
    }
    public boolean canAccess(int value)
    {
        return getAccessLevel()>=value;
    }
    
}
