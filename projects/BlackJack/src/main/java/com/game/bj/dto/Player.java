package com.game.bj.dto;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Player {
    private String name;
    private List<Card> hand = new ArrayList<>();

    private int totalNumberOfGames;
    private int numberOfWins;

    public Player(String name, int totalNumberOfGames) {
        this.totalNumberOfGames = totalNumberOfGames;
        this.name = name;
    }

    public void clearHand() {
        this.hand.clear();
    }

    public void incrementWins(){
        this.numberOfWins++;
    }
}
