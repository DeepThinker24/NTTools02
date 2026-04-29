package Collection05;

public class Test {
	public static void main(String[] args) {
		NITMap map = new NITMap(10);
		
		System.out.println(map.capacity());
		System.out.println(map.size());
		System.out.println(map);
		System.out.println();
		
		map.put("eno", 7279);
		map.put("ename", "HK");
		map.put("institute", "NiT");
		map.put("Teachers", "FSJD");
		
		System.out.println(map.capacity());
		System.out.println(map.size());
		System.out.println(map);
		System.out.println();
		
		map.put("eno", 7280);
		map.put("ename", "DK");
		map.put("institute", "NiT");
		map.put("Teachers", "FSJD");
		
		System.out.println(map.capacity());
		System.out.println(map.size());
		System.out.println(map);
		System.out.println();
	}
}
