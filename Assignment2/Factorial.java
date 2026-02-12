 import java.util.Scanner;
 
  public class Factorial{

    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter a Number :");
        int no =sc.nextInt();
        int a=1;
        for(int i = no;i > 0;i--)
        {
            a*=no;
            no--;
        }
        System.out.println("Factorial : "+a);
        sc.close();
    }
}