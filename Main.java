/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg23cs008;
import java.util.Random;

class Packet {
    int seq;
    Integer ack; 

    Packet(int seq, Integer ack) {
        this.seq = seq;
        this.ack = ack;
    }
}
public class Main {
    static Random random = new Random();
    static int clientSeq;
    static int serverSeq;
    public static Packet clientFirstPacket() {
        clientSeq = random.nextInt(900) + 100; 
        Packet p = new Packet(clientSeq, null);
        System.out.println("Client side packet sent");
        System.out.println("Sequence number - " + p.seq);
        System.out.println("Ack number – null\n");
        return p;
    }
    public static Packet serverFirstPacket(Packet prev) {
        serverSeq = random.nextInt(900) + 100;
        Packet p = new Packet(serverSeq, prev.seq + 1);
        System.out.println("Server side packet sent");
        System.out.println("Sequence number - " + p.seq);
        System.out.println("Ack number – " + p.ack + "\n");
        return p;
    }
    public static Packet clientNext(Packet received) {
        clientSeq++;
        Packet p = new Packet(clientSeq, received.seq + 1);
        System.out.println("Client side packet sent");
        System.out.println("Sequence number - " + p.seq);
        System.out.println("Ack number – " + p.ack + "\n");
        return p;
    }
    public static Packet serverNext(Packet received) {
        serverSeq++;
        Packet p = new Packet(serverSeq, received.seq + 1);
        System.out.println("Server side packet sent");
        System.out.println("Sequence number - " + p.seq);
        System.out.println("Ack number – " + p.ack + "\n");
        return p;
    }
    public static void main(String[] args) {
        Packet p1 = clientFirstPacket();       
        Packet p2 = serverFirstPacket(p1);     
        Packet p3 = clientNext(p2);          
        Packet p4 = serverNext(p3);            
        Packet p5 = clientNext(p4);            
        Packet p6 = serverNext(p5);            
        Packet p7 = clientNext(p6);            
        Packet p8 = serverNext(p7);            
    }
    
}
