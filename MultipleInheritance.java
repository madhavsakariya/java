interface base1
{
    void print();
}
interface base2
{
    void print();
}
public class MultipleInheritance implements base1,base2{

    public void print()

{
    System.out.println("hello hi");

}
public static void main(String [] args)
{
    MultipleInheritance m1= new MultipleInheritance();
    m1.print();
}
}