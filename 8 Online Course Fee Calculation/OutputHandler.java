class OutputHandler
{
    public void display(Course obj)
    {
        System.out.println("*****output*********");
        System.out.println("Course Type : "+obj.getCourseType());
        System.out.printf("Discount : %.2f\n ",obj.calculateDiscount());
        System.out.printf("Final Fee :  %.2f\n ",obj.calculateFinalFee());
    }
}