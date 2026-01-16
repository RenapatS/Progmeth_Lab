package logic;

import java.util.ArrayList;

public class UnitDeck {
    private ArrayList<CardCounter> cardsInDeck;
    private String deckName;

    public UnitDeck(String deckName){
        cardsInDeck = new ArrayList<>();
        setDeckName(deckName);
    }

    public void addCard(UnitCard newCard, int count){
        if(count<=0)return;
        CardCounter nw = new CardCounter(newCard,count);
        for(CardCounter x : cardsInDeck){
            if(x.getCard().equals(newCard)){
                x.setCount(x.getCount()+count);
                return;
            }
        }
        cardsInDeck.add(nw);
    }
    public void removeCard(UnitCard toRemove, int count){
        if(count<0 || cardsInDeck.contains(toRemove))return;
            for (CardCounter x:cardsInDeck){
                if(x.getCard().equals(toRemove)){
                    x.setCount(x.getCount() - count);
                    if(x.getCount()<=0) cardsInDeck.remove(x);
                    return;
                }
            }
    }
    public int cardCount(){
        int tt =0;
        for (CardCounter x : cardsInDeck){
            tt += x.getCount();
        }
        return tt;
    }
    public boolean existsInDeck(UnitCard card){
        for(CardCounter x : cardsInDeck){
            if(x.getCard().equals(card) && x.getCount()>0)return true;
        } return false;
    }
    public boolean equals(UnitDeck other){
        return this.getDeckName().equals(other.getDeckName());
    }

    public ArrayList<CardCounter> getCardsInDeck() {
        return cardsInDeck;
    }

    public void setCardsInDeck(ArrayList<CardCounter> cardsInDeck) {
        this.cardsInDeck = cardsInDeck;
    }

    public String getDeckName() {
        return deckName;
    }

    public void setDeckName(String deckName) {
        if (deckName == null || deckName.isBlank()) {
            this.deckName = "Untitled Deck";
        } else {
            this.deckName = deckName;
        }
    }
}
