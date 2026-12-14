import java.util.*;

/** Atbash, which maps A to Z and is its own inverse. For learning only, not for protecting real data. */
public class AtbashCipher {
    static String atbash(String s) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) out.append(c >= 'A' && c <= 'Z' ? (char) ('Z' - (c - 'A')) : c);
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(atbash("WIZARD"), "DRAZIW");
        check(atbash("HELLO"), "SVOOL");
        System.out.println("AtbashCipher: ok");
    }
}
