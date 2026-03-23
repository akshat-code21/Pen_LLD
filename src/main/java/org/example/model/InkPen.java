package org.example.model;

import org.example.strategy.OpenCloseStrategy;

public class InkPen extends Pen{
    public InkPen(String type, String inkColour, int inkLevel, boolean isOpen, OpenCloseStrategy strategy) {
        super(type, inkColour, inkLevel, isOpen, strategy);
    }
}
