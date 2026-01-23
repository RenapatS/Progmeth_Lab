package card.type;

import card.base.UnitCard;
import player.Player;

//You CAN modify the first line
public class DebuffUnitCard extends UnitCard {

	private int debuffPower;
	public DebuffUnitCard(String name, String flavorText, int bloodCost, int power, int health, int debuffPower) {
		super(name,flavorText,bloodCost,power,health);
		this.debuffPower = debuffPower;
	}
	public int attackUnit(UnitCard unitCard){
		int ans = (unitCard.getHealth()<this.getPower()) ? unitCard.getHealth() : this.getPower();
		unitCard.setHealth(unitCard.getHealth()-this.getPower());
		unitCard.setPower(unitCard.getPower()-this.debuffPower);
		return ans;
	}

	public int getDebuffPower() {
		if(debuffPower<0)return 0;
		return debuffPower;
	}

	public void setDebuffPower(int debuffPower) {
		if(debuffPower<0)debuffPower = 0;
		this.debuffPower = debuffPower;
	}
}
