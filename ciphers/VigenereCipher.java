import java.util.*;

/** Vigenere polyalphabetic cipher over A-Z. For learning only, not for protecting real data. */
public class VigenereCipher {
    static String encrypt(String s, String key) { return shift(s, key, 0); }

    static String decrypt(String s, String key) { return shift(s, key, 1); }

    private static String shift(String s, String key, int mode) {
        StringBuilder out = new StringBuilder();
        int i = 0;
        for (char c : s.toCharArray()) {
            if (c < 'A' || c > 'Z') { out.append(c); continue; }
            int k = key.charAt(i++ % key.length()) - 'A', x = c - 'A';
            int y = mode == 0 ? x + k : mode == 1 ? x - k + 26 : k - x + 26;
            out.append((char) ('A' + y % 26));
        }
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("ATTACKATDAWN", "LEMON"), "LXFOPVEFRNHR");
        check(decrypt("LXFOPVEFRNHR", "LEMON"), "ATTACKATDAWN");
        System.out.println("VigenereCipher: ok");
    }
}
