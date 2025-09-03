/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication60;
import java.util.Scanner;

public class P2 {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("enter the number of packets");

    int n = sc.nextInt();

    System.out.println("enter the number of bucket");

    int bucketcapacity = sc.nextInt();

    System.out.println("enter the number of output rate");

    int outputrate = sc.nextInt();

    int[] packetsize = new int[n];

    System.out.println("enter the size of the packets");

    for (int i = 0; i < n; i++) {

      packetsize[i] = sc.nextInt();

    }

    int remaining = 0;

    System.out.printf("%-10s %-12s %-12s %-8s %-10s %n", "Clocks", "Packetsize", "Accept", "sent", "remaining");

    for (int i = 0; i < n; i++) {

      int accept = 0, sent = 0;

      if (packetsize[i] + remaining <= bucketcapacity) {

        accept = packetsize[i];

        remaining += packetsize[i];

      } else {

        accept = bucketcapacity;

        remaining += bucketcapacity - outputrate;

        sent= outputrate;

        System.out.printf("%-10d %-12d %-12d %-8d %-10d %n", (i + 1), packetsize[i], accept, sent, remaining);
      }
      if (remaining >= outputrate) {
        sent = outputrate;
        remaining -= outputrate;
      } else {
        sent = remaining;
        remaining= 0;
      }
      System.out.printf("%-10d %-12d %-12d %-8d %-10d %n", (i + 1), packetsize[i], accept, sent, remaining);
    }
    sc.close();
  }
}
