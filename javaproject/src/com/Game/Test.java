package com.Game;

import java.util.ArrayList;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Player p1 = new Player("kalpi", false);
        Player p2 = new Player("sandy", false);
        Player p3 = new Player("sravs", false);
        Player p4 = new Player("keerthi", false);
        Player p5 = new Player("abhi", false);
        ArrayList<Player> ar = new ArrayList<Player>();
        ar.add(p1);
        ar.add(p2);
        ar.add(p3);
        ar.add(p4);
        ar.add(p5);
        SnakeAndLadderformulti.play(ar);
	}

}