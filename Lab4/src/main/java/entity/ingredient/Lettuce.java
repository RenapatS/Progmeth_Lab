package entity.ingredient;

import entity.base.Ingredient;
import entity.base.Choppable;

public class Lettuce extends Ingredient implements Choppable {
    private boolean chopState;
    public Lettuce(){
        super("Lettuce");
        this.setEdible(true);
        this.chopState = false;
    }
    @Override
    public void chop() {
        if (!this.chopState) {
            this.chopState = true;
            this.setName("Chopped Lettuce");
        }
    }

    @Override
    public boolean isChopped() {
        return this.chopState;
    }

}
