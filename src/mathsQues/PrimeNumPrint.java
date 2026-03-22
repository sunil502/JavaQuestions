package mathsQues;

import java.util.Scanner;

public class PrimeNumPrint {
    public static void main(String[] args){

        Scanner sc=new Scanner((System.in));
        int low=sc.nextInt();
        int high= sc.nextInt();
        int d=0;
        for(int i=low;i<=high;i++){
            int count=0;
            for(int div=2;div*div<=i;div++){
                if(i%div==0){
                    count++;
                    break;
                }
            }
            if(count==0){
                System.out.print(i+" ");
            }
        }

    }


//    class Solution {
//        public int countPrimes(int n) {
//            if(n<=2)
//                return 0;
//
//            boolean[] isPrime=new boolean[n];
//            for(int i=0;i<n;i++){
//                isPrime[i]=true;
//            }
//
//            isPrime[0]=false;
//            isPrime[1]=false;
//
//            for(int i=2;i*i<n;i++){
//                if(isPrime[i]){
//                    for(int j=i*i;j<n;j+=i){
//                        isPrime[j]=false;
//                    }
//                }
//            }
//            int count =0;
//            for(int i=2;i<n;i++){
//                if(isPrime[i]){
//                    count++;
//                }
//            }
//            return count;
//        }
//
//    }
}
