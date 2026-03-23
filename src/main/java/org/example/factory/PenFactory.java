package org.example.factory;

import org.example.model.BallPointPen;
import org.example.model.GelPen;
import org.example.model.InkPen;
import org.example.model.Pen;
import org.example.strategy.CapPenStrategy;
import org.example.strategy.ClickPenStrategy;
import org.example.strategy.OpenCloseStrategy;

public class PenFactory {
    public static Pen createPen(String type,String inkColour,String capType){
        OpenCloseStrategy strategy = getCapStrategy(capType);
        if(type.equals("gel")){
            return new GelPen("gel" , inkColour,100,false,strategy);
        } else if (type.equals("ball_point")) {
            return new BallPointPen("gel" , inkColour,100,false,strategy);
        }else if (type.equals("ink_pen")) {
            return new InkPen("gel" , inkColour,100,false,strategy);
        }
        throw new IllegalArgumentException("Pen with this configuration doesn't exist");
    }
    private static OpenCloseStrategy getCapStrategy(String capType){
        if(capType.equals("cap")){
            return new CapPenStrategy();
        }
        else if(capType.equals("click")){
            return new ClickPenStrategy();
        }
        throw new IllegalArgumentException("Pen with capType: " + capType + " doesn't exist.");
    }
}
