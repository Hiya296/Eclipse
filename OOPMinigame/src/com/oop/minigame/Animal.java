package com.oop.minigame;

public abstract class Animal {
	protected String name;
	protected int health;
	protected int power;
	
	public Animal(String name, int health, int power) {
		this.name = name;
		this.health = health;
		this.power = power;
	}
	
	public boolean isAlive() {
		return health > 0;
	}
	
	public abstract void attack(Animal target);
	
	public void takeDamage(int damage) {
		health -= damage;
		System.out.println(name + " takes " + damage + " damage! \nHealth left: " + health);
	}
	
	public String getName() {
		return name;
	}
	
	public int getHealth() {
		return health;
	}
}
