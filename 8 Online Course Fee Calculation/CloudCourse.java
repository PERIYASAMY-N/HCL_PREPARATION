class CloudCourse extends Course
{

    public CloudCourse(double fee) {
        super(fee);
    }
    

    @Override 
    double calculateDiscount()
    {
        return (getCourseFee()*5)/100;
    }
    @Override 
    String getCourseType()
    {
        return "Cloud Course";
    }
    double calculateFinalFee()
    {
       final double FeeValue= getCourseFee()-calculateDiscount();
       return FeeValue;
    }
}