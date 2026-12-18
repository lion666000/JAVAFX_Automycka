package com.example.javafx_automycka_projekty;

import com.example.javafx_automycka_projekty.Automobil;
import com.example.javafx_automycka_projekty.FullFrontaException;

import java.util.Scanner;

public class Fronta{
    private final int kapacita = 20;
    private final Automobil[] frontaAutomobilu;
    private int front;
    private int rear;
    private int size;

    public Fronta(Automobil[] automobil) {
        this.frontaAutomobilu = automobil;
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    // Test na prázdnou frontu
    public boolean jePrazdna() {
        return size == 0;
    }

    // Test na plnou frontu
    public boolean jePlna(){
        return size == kapacita;
    }

    public void vloz(Automobil automobil) {
        if (jePlna()) {
            throw new FullFrontaException("Fronta je plna");
        }

        rear = (rear + 1) % kapacita;
        frontaAutomobilu[rear] = automobil;
        size++;
    }

    public Automobil odeber(Automobil automobil) {
        if (jePrazdna()) {
            throw new FullFrontaException("Fronta je prazdna");
        }
        /*Zak current = frontaZaku[front];
        Zak next =  frontaZaku[front+1];*/
        //System.out.println("Obsoulzen: "+frontaZaku[front].getJmeno()+", cislo chodu: "+frontaZaku[front].getCisloChodu());
        Automobil auto = frontaAutomobilu[front];
        frontaAutomobilu[front] = null;
        front = (front + 1) % kapacita;
        size--;
        return auto;

    }

    public Automobil prvni(){
        if (jePrazdna()) {
            throw new FullFrontaException("Fronta je prazdna");
        }
        return frontaAutomobilu[front];
        //System.out.println("Chod prvního: "+frontaZaku[front].getJmeno()+" "+frontaZaku[front].getCisloChodu());

    }

    public int velikost() {
        return size;
    }
}