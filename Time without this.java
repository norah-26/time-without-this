public class Time1
{
    private int hour;
    private int minute;
    private int secound;
    public void setTime(int h , int m , int s)
    {
        if ((h>=0 && h<24)&& (m>=0 && m<60)&&(s>=0 && s<60))
        {
            hour= h;
            minute = m;
            secound = s;
        }
        else 
        throw new IllegalArgumentException("hour, minute or secound was out of range");
    }
    public String toUniversalString()
    {
        return String.format("%02d:%02d:%02d", hour , minute , secound);
    }
    public String toString ()
    {
        return String.format ("%d:%02d:%02d %s",
        ((hour==0 || hour==12)? 12 : hour% 12),
        minute,secound,(hour<12 ? "AM": "PM"));
    }
    public static void main (String []args)
    {
        Time1 time = new Time1() ;
        System.out.println("time initial universal time is :");
         System.out.println(time.toUniversalString());
         
         System.out.println("time initial standard time is :");
         System.out.println(time.toString());
         System.out.println("===========");
         time.setTime(13,20,30);
         System.out.print(" universal time after setTaime  is :");
         System.out.println( time.toUniversalString ());
         System.out.print(" standard time after setTaime  is :");
         System.out.println( time.toString ());
        System.out.println("===========");
        try {
            time.setTime(99,99,99);
        }
        catch (IllegalArgumentException e)
        {
            System.out.printf("Exception: %s\n\n",e.getMessage());
        }
        System.out.println("After attempting invaild settings:");
        System.out.print("universal time is :");
         System.out.println( time.toUniversalString ());
          System.out.print("standard time is :");
          System.out.println( time.toString ());
    }
}