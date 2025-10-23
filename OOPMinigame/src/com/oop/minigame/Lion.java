package com.oop.minigame;

public class Lion extends Animal{
	public Lion(String name) {
		super(name, 100, 25);
	}
	
	@Override
	public void attack(Animal target) {
		System.out.println(name + " roars and pounches on " + target.getName());
		target.takeDamage(power);
	}
}
