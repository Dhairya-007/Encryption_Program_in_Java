import java.util.*;

/** Repeating-key XOR with hexadecimal output. For learning only, not for protecting real data. */
public class XorCipher {
    static String encrypt(String s, String key) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) out.append(String.format("%02x", s.charAt(i) ^ key.charAt(i % key.length())));
        return out.toString();
    }

    static String decrypt(String hex, String key) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < hex.length() / 2; i++)
            out.append((char) (Integer.parseInt(hex.substring(2 * i, 2 * i + 2), 16) ^ key.charAt(i % key.length())));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("AB", "a"), "2023");
        check(decrypt(encrypt("secret", "key"), "key"), "secret");
        System.out.println("XorCipher: ok");
    }
}
