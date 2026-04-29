package com.java.hashmap;

public class Example {
	private int x;
	
	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	private int y;
	
	public Example(int x,int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public String toString() {
		return "Example [x=" + x + ", y=" + y + "]";
	}
	
	@Override
	public int hashCode() {
		return x+y;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Example e1) {
			return e1.x ==this.x  && e1.y==this.y;
		}
		return false;
	}
}
