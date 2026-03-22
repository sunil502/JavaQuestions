package mathsQues;

import java.util.Scanner;

public class ReverseANum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        while(n!=0){
            int revDig=n%10;
            n=n/10;
            System.out.println(revDig);
        }

    }
}
