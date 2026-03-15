import java.util.Scanner;

public class Primeno {
     static void isprime(int n){
           boolean bool = true;
          if(n<=1){
               bool=false;
          }
          for(int i=2;i<=Math.sqrt(n);i++){
               if(n%i==0){
                    bool=false;
                    break;
               }
          }
          if(bool){
               System.out.println("the number is prime :"+n);
          }
          else{
                System.out.println("the number is not  prime :"+n);
          }
          }

     

	public static void main(String[] args) {
          /* 1st : we will take input from the user 
             2nd : we will check that no is greater than 1 or not
             3rd: if less than 1 simply print not prime
             4th : if greater than 1 then we will use for loop 
             5th: we will use till the sqaure root of the number 
             6th: if the no is divisble by any no then its no prime number 

           */
          Scanner sc = new Scanner(System.in);
          System.out.println("enter the number");
          int n=sc.nextInt();
          isprime(n);
          sc.close();

     }

}