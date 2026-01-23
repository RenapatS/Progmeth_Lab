package card.type;

import card.base.SpellCard;
import card.base.UnitCard;

//You CAN modify the first line
public class BuffSpellCard extends SpellCard {
	private int powerIncrease;
	public BuffSpellCard(String name, String flavorText, int bloodCost, boolean isBurstSpeed, int powerIncrease) {
		super(name, flavorText, bloodCost, isBurstSpeed);
		this.powerIncrease = powerIncrease;
	}
	public void castSpell(UnitCard unitCard){
		unitCard.setPower(unitCard.getPower()+powerIncrease);
	}

	public int getPowerIncrease() {
		if(powerIncrease<1)return 1;
		return powerIncrease;
	}
	public void setPowerIncrease(int powerIncrease) {
		if(powerIncrease<1) powerIncrease = 1;
		this.powerIncrease = powerIncrease;
	}
}