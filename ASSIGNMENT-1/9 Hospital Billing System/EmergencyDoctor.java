

public class EmergencyDoctor extends Doctor
{
     public EmergencyDoctor(double charge) {
        super(charge);
    }
    String getDoctorType()
    {
        return "General Physician";
    }
     double calculateTotalBill(double testCharges)
    {
        return getCharge()+testCharges;
    }

    
}
