import java.util.*;

public class InputHandler 
{
    Scanner scan;

    public InputHandler(Scanner scan) {
        this.scan=scan;
    }

    public void start()
    {
        System.out.println("Enter the doctor type");
        int dtype=scan.nextInt();
        double testcharge=0.0;
        Doctor obj;
        switch (dtype) {
            case 1:
                obj=new GeneralPhysician(500.0);
                
                break;

            case 2:
                obj=new Specialist(1000.0);
                break;

            case 3:
                System.out.println("Enter the test charge");
                 testcharge=scan.nextDouble();
                obj=new EmergencyDoctor(1500.0);
                break;
            default:
                System.out.println("Invalid type");
                return;
        }

        System.out.println("******output*********");
        System.out.println("Doctor type : "+obj.getDoctorType());
        System.out.printf("Consultation Charge: %.2f \n ",obj.getCharge());
        if(dtype==3)
        {
            System.out.printf("Test Charge: %.2f \n ",testcharge);
            System.out.printf("TotalBill: %.2f \n ",obj.calculateTotalBill(testcharge));
        }
        else
        {System.out.printf("TotalBill: %.2f \n ",obj.getCharge());}
    }
    
    
}
