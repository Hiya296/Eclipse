package com.oop.minigame;

import java.util.*;

public class Battle {
	private Animal a1;
	private Animal a2;
	private Random rand = new Random();
	
	public Battle(Animal a1, Animal a2) {
		this.a1 = a1;
		this.a2 = a2;
	}
	
	public void start() {
		System.out.println("Let the battle begin between " + a1.getName() + " and " + a2.getName() + "!\n");
		
		while (a1.isAlive() && a2.isAlive()) {
			if (rand.nextBoolean()) {
				a1.attack(a2);
			}
			else {
				a2.attack(a1);
			}
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
		
		System.out.println("\nThe winner is: " + (a1.isAlive() ? a1.getName() : a2.getName()) + "!");
	}
}
