import java.util.*;

/** Bacon cipher, five A or B symbols per letter (26-letter version). For learning only, not for protecting real data. */
public class BaconCipher {
    static String encrypt(String s) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) for (int b = 4; b >= 0; b--) out.append(((c - 'A') >> b & 1) == 0 ? 'A' : 'B');
        return out.toString();
    }

    static String decrypt(String s) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i += 5) out.append((char) ('A' + Integer.parseInt(s.substring(i, i + 5).replace('A', '0').replace('B', '1'), 2)));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("AC"), "AAAAAAAABA");
        check(decrypt("AAAAAAAABA"), "AC");
        System.out.println("BaconCipher: ok");
    }
}
