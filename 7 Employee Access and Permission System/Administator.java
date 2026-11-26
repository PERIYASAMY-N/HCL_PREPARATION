

public class Administator implements AccessControl
{
    // @Override 
    public String getRole()
    {
        return "Administator";
    }
    public int getAccessLevel()
    {
        return 3;
    }
    public boolean canAccess(int value)
    {
        if(getAccessLevel()>=value)
        {
            return true;
        }
        return false;
    }
    
    
}
