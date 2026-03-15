import java.util.Scanner;

public class perfectno {
     static void perfect(int n){
          int sum=0;
          int p=n;
          for(int i=1 ; i<n;i++){
               if(n%i==0){
                    sum+=i;
               }
              
          }
          if(p==sum){
               System.out.println("the number is perfect no :"+n);
              }
     }
     public static void main(String[] args) {
          // now perfect no are those number whose factors are equal to that no itself is perfect number 
          Scanner sc = new Scanner(System.in);
          System.out.println("enter the number");
          int n=sc.nextInt();
          perfect(n);
          sc.close();
     
     }
}
