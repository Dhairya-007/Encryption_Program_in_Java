import java.util.*;

/** Caesar shift; decrypt with the negative shift. For learning only, not for protecting real data. */
public class CaesarCipher {
    static String shift(String s, int k) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) out.append((char) ('A' + Math.floorMod(c - 'A' + k, 26)));
            else if (Character.isLowerCase(c)) out.append((char) ('a' + Math.floorMod(c - 'a' + k, 26)));
            else out.append(c);
        }
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(shift("Hello, XYZ", 3), "Khoor, ABC");
        check(shift("Khoor, ABC", -3), "Hello, XYZ");
        System.out.println("CaesarCipher: ok");
    }
}
