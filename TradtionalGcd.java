import java.util.Scanner;

public class TradtionalGcd {
     static void gcd(int a , int b){
          int min =(a<b)?a:b; // a=6 b=8 so min 6 
          // from 6 to 1 so i=6 to 6>=6 , 
          for(int i=min;i>=1;i--){
          if(a%i==0 && b%i==0){
               System.out.println("the gcd of the two number is :"+i);
               break;
          }

     }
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
