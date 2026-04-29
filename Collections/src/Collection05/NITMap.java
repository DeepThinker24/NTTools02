package Collection05;

public class NITMap {
	private Object[] keysArray;
	private Object[] valuesArray;
	private int size;
	
	public NITMap() {
		this(10);
	}
	
	public NITMap(int capacity) {
		keysArray = new Object[capacity];
		valuesArray = new Object[capacity];
		size = 0;
	}
	
	public void put (Object key, Object value) {
		if(size()==capacity()) {
			grow();
		}
		keysArray[size]=key;
		valuesArray[size]=value;
		size++;
	}
	
	private void grow() {
		Object[] nextKeysArray = new Object[capacity()*2];
		Object[] nextValuesArray=new Object[capacity()*2];
		
		for(int i=0; i<keysArray.length; i++) {
			nextKeysArray[i]=keysArray[i];
			nextValuesArray[i] = valuesArray[i];
		}
		keysArray=nextKeysArray;
		valuesArray=nextValuesArray;
	}
	
	public int capacity() {
		return keysArray.length;
	}
	
	public int size() {
		return size;
	}
	
	@Override
	public String toString() {
		if(size==0)
			return "{}";
		
		StringBuilder sb = new StringBuilder();
		sb.append("{");
		for(int i=0; i<size(); i++) {
			sb.append(keysArray[i]);
			sb.append("=");
			sb.append(valuesArray[i]);
			sb.append(",  ");
			sb.append("\n");
		}
		int lastIndex = sb.lastIndexOf(",  ");
		sb.delete(lastIndex, lastIndex+2);
		sb.append("}");
		return sb.toString();
	}
}
