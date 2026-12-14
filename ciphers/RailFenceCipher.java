import java.util.*;

/** Rail fence zigzag transposition. For learning only, not for protecting real data. */
public class RailFenceCipher {
    static int[] order(int n, int rails) {
        int[] out = new int[n];
        int k = 0, period = Math.max(1, 2 * (rails - 1));
        for (int r = 0; r < rails; r++)
            for (int i = 0; i < n; i++) if (Math.min(i % period, period - i % period) == r) out[k++] = i;
        return out;
    }

    static String encrypt(String s, int rails) {
        StringBuilder out = new StringBuilder();
        for (int i : order(s.length(), rails)) out.append(s.charAt(i));
        return out.toString();
    }

    static String decrypt(String s, int rails) {
        char[] out = new char[s.length()];
        int k = 0;
        for (int i : order(s.length(), rails)) out[i] = s.charAt(k++);
        return new String(out);
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encrypt("WEAREDISCOVEREDFLEEATONCE", 3), "WECRLTEERDSOEEFEAOCAIVDEN");
        check(decrypt("WECRLTEERDSOEEFEAOCAIVDEN", 3), "WEAREDISCOVEREDFLEEATONCE");
        System.out.println("RailFenceCipher: ok");
    }
}
