package org.example;

import org.example.factory.PenFactory;
import org.example.model.Pen;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BallPoint Pen (Click) ===");
        Pen ballPoint = PenFactory.createPen("ballpoint", "Blue", "click");
        System.out.println(ballPoint);
        ballPoint.start();
        ballPoint.write("Hello, World!");
        ballPoint.close();
        System.out.println();

        System.out.println("=== Gel Pen (Cap) ===");
        Pen gelPen = PenFactory.createPen("gel", "Red", "cap");
        System.out.println(gelPen);
        gelPen.start();
        gelPen.write("Writing using Gel Pen.");
        gelPen.refill("Red");
        gelPen.write("Writing after refill.");
        gelPen.close();
        System.out.println();

        System.out.println("=== Ink Pen (Cap) ===");
        Pen inkPen = PenFactory.createPen("ink", "Green", "cap");
        System.out.println(inkPen);
        inkPen.start();
        inkPen.write("Writing using Ink Pen.");
        inkPen.refill("Green");
        inkPen.write("Writing after cartridge replacement.");
        inkPen.close();
        System.out.println();
    }
}