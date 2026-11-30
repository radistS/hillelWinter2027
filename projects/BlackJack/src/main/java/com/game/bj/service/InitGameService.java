package com.game.bj.service;

import com.game.bj.dto.Player;
import java.util.Scanner;

public class InitGameService {
    public Player init(Scanner sc){
        System.out.println("Please enter your name...");
        String name = sc.nextLine();
        System.out.println("Please enter number of games...");
        int number = sc.nextInt();

        return new Player(name, number);
    }


}
