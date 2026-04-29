package Collection11;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;

public class HashSetCapacity {
    public static void main(String[] args) throws Exception {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < 20; i++) {
            set.add(i);
            System.out.println("Size: " + set.size() + " | Capacity: " + getCapacity(set));
        }
    }

    static int getCapacity(HashSet<?> set) throws Exception {
        Field mapField = HashSet.class.getDeclaredField("map");
        mapField.setAccessible(true);
        HashMap<?, ?> map = (HashMap<?, ?>) mapField.get(set);

        Field tableField = HashMap.class.getDeclaredField("table");
        tableField.setAccessible(true);
        Object[] table = (Object[]) tableField.get(map);

        return table == null ? 0 : table.length;
    }
}
