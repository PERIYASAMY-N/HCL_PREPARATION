class InputValidation
{
    public static boolean checkType(int val)
    {
        if(val<1 || val>3)
        {
            throw new IllegalArgumentException("Invalid course type");
        }
        else
        {
            return true;
        }
    }

    public static boolean checkFee(double val)
    {
        if(val<0.0 || val>1000000.0)
        {
            throw new IllegalArgumentException("Invalid course Fee");
        }
        else
        {
            return true;
        }
    }
}