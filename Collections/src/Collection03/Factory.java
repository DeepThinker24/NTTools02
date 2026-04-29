package Collection03;

import java.util.ArrayList;

public class Factory {
	public ArrayList order(int order) {
		ArrayList a1 = new ArrayList(order);
		
		for(int i=1; i<=order; i++) {
			Bike bike = new Bike();
			a1.add(bike);
		}
		return a1;
	}
}
