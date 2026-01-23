package card.type;

import card.base.UnitCard;
import player.Player;

//You CAN modify the first line
public class LeaderUnitCard extends UnitCard {
	private int buffPower;
	private int buffHealth;
	public LeaderUnitCard(String name, String flavorText, int bloodCost, int power, int health, int buffPower, int buffHealth) {
		super(name, flavorText, bloodCost, power, health);
		this.buffPower = buffPower;
		this.buffHealth = buffHealth;
	}

	public int attackUnit(UnitCard unitCard){
		int h = unitCard.getHealth(), p = this.getPower();
		unitCard.setHealth(h-p);
		return (h<p) ? h : p;

	}

	public void buffUnit(UnitCard[] alliesCard){
		for(UnitCard x : alliesCard){
			if(x==null)continue;
			x.setPower(x.getPower()+buffPower);
			x.setHealth(x.getHealth()+buffHealth);
		}
	}

	public int getBuffPower() {
		if(buffPower<0)return 0;
		return buffPower;
	}
	public int getBuffHealth() {
		if(buffHealth<0)return 0;
		return buffHealth;
	}
	public void setBuffPower(int buffPower) {
		if(buffPower<0)buffPower=0;
		this.buffPower = buffPower;
	}
	public void setBuffHealth(int buffHealth) {
		if(buffHealth<0)buffHealth=0;
		this.buffHealth = buffHealth;
	}

	@Override
	public String toString() {
		return super.getName() + " (POW: " + super.getPower() + ", HP: " + super.getHealth() + 
				" | POW Inc: "+ this.getBuffPower() + ", HP Inc: " + this.getBuffHealth() + ")";
	}

}