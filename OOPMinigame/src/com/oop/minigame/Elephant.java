package com.oop.minigame;

public class Elephant extends Animal {
	
	public Elephant(String name) {
		super(name, 120, 20);
	}
	
	public void attack(Animal target) {
		System.out.println(name + "charges and hits " + target.getName() + " with a tusk!");
		target.takeDamage(power);
	}
}
