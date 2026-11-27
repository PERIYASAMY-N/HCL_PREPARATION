class ProgrammingCourse extends Course
{

    public ProgrammingCourse(double fee) {
        super(fee);
    }
    
   
    @Override 
    double calculateDiscount()
    {
        return (getCourseFee()*10)/100;
    }
    @Override 
    String getCourseType()
    {
        return "Data Science";
    }
    double calculateFinalFee()
    {
       final double FeeValue= getCourseFee()-calculateDiscount();
       return FeeValue;
    }
}