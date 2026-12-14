import java.util.*;

/** Beaufort cipher, its own inverse under the same key. For learning only, not for protecting real data. */
public class BeaufortCipher {
    static String beaufort(String s, String key) { return shift(s, key, 2); }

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
        check(beaufort("DEFENDTHEEASTWALLOFTHECASTLE", "FORTIFICATION"), "CKMPVCPVWPIWUJOGIUAPVWRIWUUK");
        check(beaufort(beaufort("HELLO", "KEY"), "KEY"), "HELLO");
        System.out.println("BeaufortCipher: ok");
    }
}
