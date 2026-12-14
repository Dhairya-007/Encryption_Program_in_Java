import java.util.*;

/** Gronsfeld cipher, a Vigenere variant with a digit key. For learning only, not for protecting real data. */
public class GronsfeldCipher {
    static String encrypt(String s, String key) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) out.append((char) ('A' + (s.charAt(i) - 'A' + key.charAt(i % key.length()) - '0') % 26));
        return out.toString();
    }

    static String decrypt(String s, String key) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) out.append((char) ('A' + (s.charAt(i) - 'A' - (key.charAt(i % key.length()) - '0') + 26) % 26));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("ABC", "123"), "BDF");
        check(decrypt("BDF", "123"), "ABC");
        System.out.println("GronsfeldCipher: ok");
    }
}
