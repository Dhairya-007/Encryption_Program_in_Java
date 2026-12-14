import java.util.*;

/** Polybius square coordinates, with J merged into I. For learning only, not for protecting real data. */
public class PolybiusSquare {
    static final String SQ = "ABCDEFGHIKLMNOPQRSTUVWXYZ";

    static String encrypt(String s) {
        StringBuilder out = new StringBuilder();
        for (char c : s.replace('J', 'I').toCharArray()) out.append(SQ.indexOf(c) / 5 + 1).append(SQ.indexOf(c) % 5 + 1);
        return out.toString();
    }

    static String decrypt(String s) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i += 2) out.append(SQ.charAt((s.charAt(i) - '1') * 5 + s.charAt(i + 1) - '1'));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("BAT"), "121144");
        check(decrypt("121144"), "BAT");
        System.out.println("PolybiusSquare: ok");
    }
}
