package org.example.model;

import org.example.strategy.OpenCloseStrategy;

public abstract class Pen {
    private final String type;
    private String inkColour;
    private int inkLevel;
    private boolean isOpen;
    private final OpenCloseStrategy strategy;

    public Pen(String type, String inkColour, int inkLevel, boolean isOpen, OpenCloseStrategy strategy) {
        this.type = type;
        this.inkColour = inkColour;
        this.inkLevel = inkLevel;
        this.isOpen = isOpen;
        this.strategy = strategy;
    }

    public void start(){
        if(isOpen){
            System.out.println("Pen is already open.");
            return;
        }
        strategy.open();
        isOpen = true;
        System.out.println("Pen is ready to write.");
    }

    public void write(String text){
        if(!isOpen){
            System.out.println("Pen is not open. Please start the pen before writing.");
            return;
        }
        if(inkLevel <=0){
            System.out.println("Not enough ink in pen to write.");
            return;
        }
        System.out.println(type + " pen wrote: " + text);
    }

    public void close(){
        if(!isOpen) {
            System.out.println("Pen is not open. Please start the pen before writing.");
            return;
        }
        strategy.close();
        isOpen = false;
        System.out.println("Pen is closed now.");
    }

    public void refill(String inkColour){
        this.inkColour = inkColour;
        inkLevel = 100;
        System.out.println("Refilled " + type + " pen with " + this.inkColour + " ink fully.");
    }
}
