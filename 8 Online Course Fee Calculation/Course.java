abstract class Course
{
    private double courseFee;
    Course(double fee)
    {
        this.courseFee=fee;
    }

    public  double getCourseFee()
    {
        return courseFee;
    }
    abstract double calculateDiscount();
    abstract String getCourseType();
    double calculateFinalFee()
    {
        return 0;
    }
}