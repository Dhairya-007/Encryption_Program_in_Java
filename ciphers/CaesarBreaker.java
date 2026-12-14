import java.util.*;

/** Break a Caesar shift by scoring letters against common English ones. For learning only, not for protecting real data. */
public class CaesarBreaker {
    static String shift(String s, int k) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) out.append((char) ('A' + Math.floorMod(c - 'A' + k, 26)));
            else if (Character.isLowerCase(c)) out.append((char) ('a' + Math.floorMod(c - 'a' + k, 26)));
            else out.append(c);
        }
        return out.toString();
    }

    static String crack(String s) {
        String best = s;
        int top = -1;
        for (int k = 0; k < 26; k++) {
            String t = shift(s, k);
            int score = 0;
            for (char c : t.toCharArray()) if ("etaoinshr".indexOf(Character.toLowerCase(c)) >= 0) score++;
            if (score > top) { top = score; best = t; }
        }
        return best;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(crack(shift("attack the eastern entrance at noon", 7)), "attack the eastern entrance at noon");
        System.out.println("CaesarBreaker: ok");
    }
}
