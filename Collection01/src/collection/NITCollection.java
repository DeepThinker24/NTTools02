package collection;

public class NITCollection {
	private Object[] elementData;
	private int elementCount;
	
	public NITCollection(){
		this(10);
	}
	public NITCollection(int capacity) {
		elementData = new Object[capacity];
		elementCount = 0;
	}
	
	public void add(Object obj) {
		if(size()==capacity()) {
			grow();
		}
		elementData[elementCount]=obj;
		elementCount++;
	}
	public int capacity() {
		return elementData.length;
	}
	public int size() {
		return elementCount;
	}
	 
	private void grow() {
		Object[] nextArray = new Object[capacity()*2];
		for(int i=1; i<elementData.length;i++) {
			nextArray[i]=elementData[i];
		}
		elementData=nextArray;
	}
	
	@Override
	public String toString() {
		if(this.size()==0)
			return "[]";
		StringBuilder sb = new StringBuilder();
		sb.append("[");
		for(int i=0; i<size(); i++) {
			sb.append(elementData[i]);
			sb.append(",  ");
		}
		int lastIndex = sb.lastIndexOf(",  ");
		sb.delete(lastIndex, lastIndex+2);
		sb.append("]");
		return sb.toString();
	}
	
	public boolean contains(Object obj) {
		for(int i=0; i<elementCount; i++) {
			if(obj.equals(elementData[i])) {
				return true;
			}
		}
		return false;
	}
}
