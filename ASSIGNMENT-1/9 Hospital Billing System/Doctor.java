
abstract  class Doctor 
{
    private double consultationCharge;
    Doctor(double charge)
    {
        this.consultationCharge=charge;
    }
    public double getCharge()
    {
        return consultationCharge;
    }
    abstract String getDoctorType();

    double calculateTotalBill(double testCharges)
    {
        return 0;
    }
    
}
