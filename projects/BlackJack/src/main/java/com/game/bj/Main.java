package com.game.bj;

import com.game.bj.dto.Card;
import com.game.bj.dto.GameResult;
import com.game.bj.dto.Player;
import com.game.bj.service.DeckService;
import com.game.bj.service.GameService;
import com.game.bj.service.InitGameService;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Black Jack 2026 ... v.0.0.1");

        Scanner sc = new Scanner(System.in);

        Player player = new InitGameService().init(sc);

        System.out.println(String.format("Welcome %s to the game ...", player.getName()));

        DeckService ds = new DeckService();
        GameService gs = new GameService();
        ds.createDeck(1);
        int counter = 1;

        do {
            System.out.println("-------------->>>>");
            System.out.println(String.format("%s game form %s games", counter, player.getTotalNumberOfGames()));
            sc.nextLine();
            game(player, ds, gs,  sc);

            List<Card> compHand = gs.getComputerHand(ds.getDeck());

            int pScore =gs.calculateHandScore(player.getHand());
            int cScore = gs.calculateHandScore(compHand);

            System.out.println("player hand : " + player.getHand() + " >>>> score : " + pScore);
            System.out.println("computer hand : " + compHand + " >>>> score : " + cScore);

            GameResult gr = gs.getGameResult(pScore, cScore);
            System.out.println(gr);

            if (GameResult.PLAYER.equals(gr)){
                player.incrementWins();
            }


        } while (nextGame(counter++, player.getTotalNumberOfGames(), sc));

        System.out.println(String.format("Total  game result: wins %s from %s", player.getNumberOfWins(), player.getTotalNumberOfGames()));
        System.out.println("The end");

    }

    private static void game(Player player, DeckService ds, GameService gs,  Scanner sc) {
        String nextCard;
        player.clearHand();
        do {
            List<Card> hand = player.getHand();
            if (hand.isEmpty()){
                hand.add(ds.dealCard());
            }
            hand.add(ds.dealCard());
            int score = gs.calculateHandScore(hand);
            System.out.println("player hand : " + hand + " >>>> score : " + score);
            if (score < 21){
                System.out.println("Next card ... [Y/N]");
                nextCard = sc.nextLine().toUpperCase();
            } else {
                break;
            }

        } while(nextCard.equals("Y"));



    }

    private static boolean nextGame(int gameNumber, int totalNumberOfGames, Scanner sc) {
        if (gameNumber != totalNumberOfGames){
            System.out.println("Next game... [Y/N]");
            String input = sc.nextLine().toUpperCase();
            if (input.equals("N"))
                return false;
            else if (input.equals("Y"))
                return true;
        } else {
            return false;
        }
        return true;
    }
}
