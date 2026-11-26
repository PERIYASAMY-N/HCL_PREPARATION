

public class Developer implements AccessControl
{
    public String getRole()
    {
        return "Developer";
    }
    public int getAccessLevel()
    {
        return 2;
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
