import java.util.*;

/** Affine cipher E(x) = (ax + b) mod 26, where a is coprime with 26. For learning only, not for protecting real data. */
public class AffineCipher {
    static String encrypt(String s, int a, int b) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) out.append((char) ('A' + (a * (c - 'A') + b) % 26));
        return out.toString();
    }

    static String decrypt(String s, int a, int b) {
        StringBuilder out = new StringBuilder();
        int inv = java.math.BigInteger.valueOf(a).modInverse(java.math.BigInteger.valueOf(26)).intValue();
        for (char c : s.toCharArray()) out.append((char) ('A' + Math.floorMod(inv * (c - 'A' - b), 26)));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("AFFINECIPHER", 5, 8), "IHHWVCSWFRCP");
        check(decrypt("IHHWVCSWFRCP", 5, 8), "AFFINECIPHER");
        System.out.println("AffineCipher: ok");
    }
}
