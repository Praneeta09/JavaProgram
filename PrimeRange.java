import java.util.Scanner;

public class PrimeRange {
     static void isprime(int start , int end){
           int count=0;
         for(int num=start;num<=end;num++){
          if(num<=1){
               continue;
          }
          boolean bool = true;
         
         // int total=0;
          for(int i=2;i<=Math.sqrt(num);i++){
               if(num%i==0){
                     bool=false;
                    break;
               }
          
          }
          if(bool){
              count++;
               System.out.println(num + " is prime");
                
          }
     }
           System.out.println(count);
          }
          
         

     public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
          System.out.println("enter the number from where you want to start :");
          int start=sc.nextInt();
          System.out.println("enter the number from where you want to stop :");
          int end=sc.nextInt();
          isprime(start,end);
          sc.close();

     }
}
