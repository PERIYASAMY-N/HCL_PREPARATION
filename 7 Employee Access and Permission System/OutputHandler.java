

public class OutputHandler 
{
    // private int role;
   private  int level;
   OutputHandler(int val)
   {
    // this.role=role;
    this.level=val;
   }
   public void display(AccessControl obj)
   {
    System.out.println("************ output****************");
    System.out.println("Role "+obj.getRole());
    System.out.println("Access Level  "+obj.getAccessLevel());
    if(obj.canAccess(level))
    {
        System.out.println("Can Access  "+"True");
    }
    else{
        System.out.println("Can Access  "+"False");
    }
   }
    
}
