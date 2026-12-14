import java.util.*;

/** ROT13, its own inverse. For learning only, not for protecting real data. */
public class Rot13 {
    static String rot13(String s) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) out.append((char) ('A' + Math.floorMod(c - 'A' + 13, 26)));
            else if (Character.isLowerCase(c)) out.append((char) ('a' + Math.floorMod(c - 'a' + 13, 26)));
            else out.append(c);
        }
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(rot13("Hello"), "Uryyb");
        check(rot13("Uryyb"), "Hello");
        System.out.println("Rot13: ok");
    }
}
