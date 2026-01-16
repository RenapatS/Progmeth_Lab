package logic.unit;

import java.util.ArrayList;

public class BaseUnit {
    private int row;
    private int column;
    private boolean isWhite;
    private String name;
    protected int hp;
    protected int power;
    protected boolean isFlying;
    public BaseUnit(int startColumn, int startRow, boolean isWhite, String name){
        this.power = 1;
        this.isFlying = false;
        this.hp = 2;
        this.column = startColumn;
        this.row = startRow;
        this.isWhite = isWhite;
        this.name = name;
    }

    public boolean move(int direction){
        if(direction>=0 && direction<=3){
            if(row+1<5 && direction==0) {
                this.row++;    return true;
            }else if(column+1<5 && direction==1) {
                this.column++; return true;
            }else if(row-1>=0 && direction==2) {
                this.row--;    return true;
            }else if(column-1>=0 && direction==3) {
                this.column--; return true;
            }
        }
        return false;
    }

    public void attack(ArrayList<BaseUnit> targetPieces){
        for (BaseUnit x : targetPieces){
            if(!x.isFlying && x.row == this.row && x.column == this.column){
                System.out.println(this.getName() + " attacks " + x.getName());
                x.hp -= this.power;
            }
        }
    }

    public int getRow() {
        if(row<0) row = 0;
        else if(row>4) row = 4;
        return row;
    }

    public void setRow(int row) {
        if(row<0) row = 0;
        else if(row>4) row = 4;
        this.row = row;
    }

    public int getColumn() {
        if(column<0)column=0;
        else if(column>4) column = 4;
        return column;
    }

    public void setColumn(int column) {
        if(column<0)column=0;
        else if(column>4) column = 4;
        this.column = column;
    }

    public boolean isWhite() {
        return isWhite;
    }

    public void setWhite(boolean white) {
        isWhite = white;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getPower() {
        return power;
    }

    public boolean isFlying() {
        return isFlying;
    }

}
