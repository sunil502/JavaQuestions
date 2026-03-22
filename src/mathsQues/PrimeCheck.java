package mathsQues;

import java.util.*;

public class PrimeCheck {
    public static void main(String[] args){
        Scanner sc=new Scanner((System.in));
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            int count=0;

            if(num <= 1){
                System.out.println("not a prime number");
                continue;
            }
            for(int div=2;div*div<=num; div++){

                if(num%div==0){
                    count++;
                    break;
                }
            }

            if(count==0){
                System.out.println("prime number");
            }else{
                System.out.println("not a prime number");
            }
        }


    }
}
