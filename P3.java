/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication60;
import java.util.Scanner;
import java.math.BigInteger;

/**
 *
 * @author m
 */
public class P3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first prime number P:");
        int p=sc.nextInt();
         System.out.println("Enter the second prime number P:");
        int q=sc.nextInt();
        int n=p*q;
        int phi=(p-1)*(q-1);
        int e=2;
        while(gcd(e,phi)!=1){
            e++;
        }
        int d=0;
        for(int i=1;i<phi;i++){
         if((i*e)%phi==1){   
         d=i;
         break;
         }
    }
        System.out.println("\n public key(e,n)=("+e+","+n+")");
        int msg=sc.nextInt();
        BigInteger m=BigInteger.valueOf(msg);
         BigInteger C=m.pow(e).mod(BigInteger.valueOf(n));
         System.out.println("Decrypted message:"+d);
         sc.close();
        
}
    public static int gcd(int a,int b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
}
