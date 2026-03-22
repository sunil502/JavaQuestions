package mathsQues;

import java.util.Scanner;

public class FibonacciNum {
    public static void  main(String[] args){
        int a=0;
        int b=1;
        int c;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        System.out.println(a);
        System.out.println(b);

        for(int i=2;i<n;i++){
            c=a+b;
            a=b;
            b=c;
            System.out.println(c);
        }
    }
}
