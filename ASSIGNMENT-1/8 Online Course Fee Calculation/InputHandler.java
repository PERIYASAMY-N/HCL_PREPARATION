import java.util.Scanner;

class InputHandler 
{
    Scanner scan;
    InputHandler(Scanner scan)
    {
        this.scan=scan;
    }
    public void start()
    {
        System.out.println("Enter your CourseType");
        int ctype=scan.nextInt();

        InputValidation.checkType(ctype);
        System.out.println("Enter your courseFee");
        double cfee=scan.nextDouble();
        InputValidation.checkFee(cfee);

        Course obj;
        switch(ctype)
        {
            case 1:
                obj=new ProgrammingCourse(cfee);
                break;
            case 2:
                obj= new DataScienceCourse(cfee);
                break;
            case 3:
                obj=new CloudCourse(cfee);
                break;
            default :
                System.out.println("Invalid course Type");
                return;
        }
        OutputHandler opt=new OutputHandler();
        opt.display(obj);


    }
}