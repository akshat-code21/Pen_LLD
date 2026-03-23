package org.example.model;

import org.example.strategy.OpenCloseStrategy;

public class BallPointPen extends Pen{
    public BallPointPen(String type, String inkColour, int inkLevel, boolean isOpen, OpenCloseStrategy strategy) {
        super(type, inkColour, inkLevel, isOpen, strategy);
    }
}
