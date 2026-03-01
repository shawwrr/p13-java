//wap to input number from user and reverse it
import java.util.*;
public class p13 
{
    public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
System.out.println("enter the number you want to reverse");
int number = sc.nextInt();
int reverse;
while(number!=0)
{
reverse=number%10;
System.out.print(reverse);
number=number/10;
}
}
}