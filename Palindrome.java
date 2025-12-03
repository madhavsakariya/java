import java.util.*;

class Palindrome
{
    public static void main(String args[])
{
    Scanner s=new Scanner(System.in);
    System.out.println("Enter Number to be Checked: ");
     int ans=0;
    int r;
    int num=s.nextInt();
    int temp=num;
    while(temp!=0){
    r=temp%10;
    ans=ans*10+r;
    temp/=10;
    }
if(ans==num)
{
    System.out.println("Number is Palindrome");
}
else
{
    System.out.println("Number is not Palindrome");
}
}

    
}