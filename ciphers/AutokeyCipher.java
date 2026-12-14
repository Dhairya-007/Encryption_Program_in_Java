import java.util.*;

/** Autokey cipher, which extends the key with the plaintext. For learning only, not for protecting real data. */
public class AutokeyCipher {
    static String encrypt(String s, String key) {
        StringBuilder out = new StringBuilder();
        String k = key + s;
        for (int i = 0; i < s.length(); i++) out.append((char) ('A' + (s.charAt(i) + k.charAt(i) - 2 * 'A') % 26));
        return out.toString();
    }

    static String decrypt(String s, String key) {
        StringBuilder out = new StringBuilder();
        StringBuilder k = new StringBuilder(key);
        for (int i = 0; i < s.length(); i++) {
            char p = (char) ('A' + (s.charAt(i) - k.charAt(i) + 26) % 26);
            out.append(p);
            k.append(p);
        }
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("ATTACKATDAWN", "QUEENLY"), "QNXEPVYTWTWP");
        check(decrypt("QNXEPVYTWTWP", "QUEENLY"), "ATTACKATDAWN");
        System.out.println("AutokeyCipher: ok");
    }
}
