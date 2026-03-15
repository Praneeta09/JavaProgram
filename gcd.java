import java.util.Scanner;

public class gcd {
     static void gcd(int a , int b){
          int x=a;
          int y=b;
          while(b>0){
               int rem = a%b;
               a=b;
               b=rem;
          }
          System.out.println("the gcd of the two number is :"+a);
          int gcd=a;
          int lcm=(x*y)/gcd;
          System.out.println("the lcm of the two number is :"+lcm);
     }
     public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          System.out.println("enter the first number:");
          int a = sc.nextInt();
          System.out.println("enter the second number:");
          int b = sc.nextInt();
          gcd(a,b);
          sc.close();

     }
}
