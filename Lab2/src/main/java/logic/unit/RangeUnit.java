package logic.unit;

import java.util.ArrayList;

public class RangeUnit extends BaseUnit{
    public RangeUnit(int startColumn,int startRow, boolean isWhite, String name){
        super(startColumn, startRow, isWhite, name);
        this.hp = 2;
    }
    public void attack(ArrayList<BaseUnit> targetPieces){
        for (BaseUnit x : targetPieces ) {
            if(x.getRow()<0||x.getColumn()<0||x.getRow()>4||x.getColumn()>4)continue;

            if(this.isWhite() && x.getRow() == this.getRow() + 1 && x.getColumn() == this.getColumn()){
                System.out.println(this.getName() + " attacks " + x.getName());
                x.setHp(x.getHp() - this.power);
            }else if (!this.isWhite() && x.getRow() == this.getRow() - 1 && x.getColumn() == this.getColumn()) {
                System.out.println(this.getName() + " attacks " + x.getName());
                x.setHp(x.getHp() - this.power);
            }
        }
    }
}
