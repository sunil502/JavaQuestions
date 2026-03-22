package mathsQues;

import java.util.*;
public class InverseNum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();

        int inv=0;

        int opp=1;
        while(n!=0){
            int od=n%10;
            int id=opp;
            int ip=od;
             inv=inv+id*(int)Math.pow(10,ip-1);

             n=n/10;
             opp++;
        }
        System.out.println(inv);
    }

}
