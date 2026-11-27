class DataScienceCourse extends Course
{

    public DataScienceCourse(double fee) {
        super(fee);
    }
    
    
    @Override 
    double calculateDiscount()
    {
        return (getCourseFee()*15)/100;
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