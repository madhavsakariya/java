class Demo
{
    String stuname;
    int rollno;
    double cgpa;

    Demo (String name,int roll,double cg)
    {
        stuname = name;
        rollno=roll;
        cgpa=cg;
    }
    void input_data(Demo dx,Demo dy)
    {
    if(dx.cgpa>dy.cgpa)
    {
        System.out.println(dx.stuname + " got A");
    }
    else
    {
        System.out.println(dy.stuname + " got A");
    }
    }

}
public class Pr17
{
    public static void main(String [] args)
{
    Demo d1=new Demo ("Akash",12,7.5);
    Demo d2=new Demo ("Rakesh",195,4.6);

    d1.input_data(d1,d2);
}

}
