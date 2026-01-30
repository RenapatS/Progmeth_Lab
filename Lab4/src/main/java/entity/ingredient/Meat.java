package entity.ingredient;

import entity.base.Choppable;
import entity.base.Cookable;
import entity.base.Ingredient;
import logic.StringUtil;

public class Meat extends Ingredient implements Choppable,Cookable {
    private boolean chopState;
    private int cookedPercentage;
    public Meat(){
        super("Meat");
        this.chopState = false;
        cookedPercentage = 0;
    }

    public int getCookedPercentage() {
        return cookedPercentage;
    }

    public void setCookedPercentage(int cookedPercentage) {
        this.cookedPercentage = cookedPercentage;
    }

    @Override
    public void chop(){
        if(isChopped())return;
        this.chopState = true;
        setName("Minced Meat");
    }
    public boolean isChopped(){
        return chopState;
    }
    public void cook(){
        if(!isChopped()){
            setCookedPercentage(getCookedPercentage()+10);
            int x = cookedPercentage;
            if(0<x && x<=50){
                setName("Raw Meat");
                setEdible(false);
            }else if(50<x && x<=80){
                setName("Medium Rare Steak");
                setEdible(true);
            }else if(80<x && x<=100){
                setName("Well Done Steak");
                setEdible(true);
            }else if(x>100){
                setName("Burnt Steak");
                setEdible(false);
            }
        }
        else{
            setCookedPercentage(getCookedPercentage()+15);
            int x = cookedPercentage;
            if(0<x && x<=80){
                setName("Raw Burger");
                setEdible(false);
            }else if(80<x && x<=100){
                setName("Cooked Burger");
                setEdible(true);
            }else if(x>100){
                setName("Burnt Burger");
                setEdible(false);
            }
        }


    }
    public boolean isBurnt(){
        if(cookedPercentage>100)return true;
        return false;
    }
    public String toString(){
        return StringUtil.formatNamePercentage(getName(),cookedPercentage);
    }
}
