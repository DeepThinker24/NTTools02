package collection;

public class Example implements Comparable<Example>{
	private int x;
	private int y;
	Example(int x, int y){
		this.x=x;
		this.y=y;
	}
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
	@Override
	public String toString() {
		return "Example("+x+", "+y+")";
	}
	
	@Override
	public int compareTo(Example o) {
		if(this.x != o.x) {
			return this.x-o.x;
		}
		else {
			return this.y-o.y;
		}
	}
}
