package Collection13_HashMap;
import java.util.Scanner;

class Solution {

    int javaIntType(Scanner sc) {
        return sc.nextInt();
    }

    String javaStringType(Scanner sc) {
        return sc.next();
    }

    float javaFloatType(Scanner sc) {
        return sc.nextFloat();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Solution sol = new Solution();

        int intValue = sol.javaIntType(sc);
        String stringValue = sol.javaStringType(sc);
        float floatValue = sol.javaFloatType(sc);

        System.out.println(intValue);
        System.out.println(stringValue);
        System.out.println(floatValue);

        sc.close();
    }
}
