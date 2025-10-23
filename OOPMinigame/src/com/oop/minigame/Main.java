package com.oop.minigame;

public class Main {

	public static void main(String[] args) {
		Animal lion = new Lion("Leo the Lion");
		Animal elephant = new Elephant("Ella the Elephant");
		
		Battle battle = new Battle(lion, elephant);
		battle.start();
	}

}
