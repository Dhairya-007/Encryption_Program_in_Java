import java.util.*;

/** Scytale transposition: write in rows, read in columns. For learning only, not for protecting real data. */
public class ScytaleCipher {
    static String encrypt(String s, int cols) {
        StringBuilder out = new StringBuilder();
        for (int c = 0; c < cols; c++) for (int i = c; i < s.length(); i += cols) out.append(s.charAt(i));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("ABCDEF", 3), "ADBECF");
        check(encrypt("ADBECF", 2), "ABCDEF");
        System.out.println("ScytaleCipher: ok");
    }
}
