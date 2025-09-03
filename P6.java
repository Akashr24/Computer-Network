/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication60;

/**
 *
 * @author m
 */
import java.util.Scanner;

public class P6{
    static String msg;
    static String genPoly = "110010";
    static char t[] = new char[128]; 
    static char cs[] = new char[128]; 
    static char g[] = new char[128];
    static int mlen, glen;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter the message (in bits): ");
        msg = sc.nextLine();

        mlen = msg.length();
        System.out.println("mlen = " + mlen);

       
        for (int i = 0; i < mlen; i++) {
            t[i] = msg.charAt(i);
            System.out.println("t[" + i + "]=" + t[i]);
        }

        
        glen = genPoly.length();
        for (int i = 0; i < glen; i++) {
            g[i] = genPoly.charAt(i);
            System.out.println("g[" + i + "]=" + g[i]);
        }
        System.out.println("glen = " + glen);

        
        for (int i = mlen; i < mlen + glen - 1; i++) {
            t[i] = '0';
        }

        
        System.out.print("Final t[] after appending zeros: ");
        for (int i = 0; i < mlen + glen - 1; i++) {
            System.out.print("t[" + i + "]=" + t[i] + " ");
        }
    }
}
