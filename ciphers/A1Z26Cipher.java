import java.util.*;

/** A1Z26: letters as their position in the alphabet. For learning only, not for protecting real data. */
public class A1Z26Cipher {
    static String encrypt(String s) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) out.append(out.length() == 0 ? "" : "-").append(c - 'A' + 1);
        return out.toString();
    }

    static String decrypt(String s) {
        StringBuilder out = new StringBuilder();
        for (String p : s.split("-")) out.append((char) ('A' + Integer.parseInt(p) - 1));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("CAZ"), "3-1-26");
        check(decrypt("3-1-26"), "CAZ");
        System.out.println("A1Z26Cipher: ok");
    }
}
