import java.util.*;

/** Run-length encoding for text without digits. For learning only, not for protecting real data. */
public class RunLengthCodec {
    static String encode(String s) {
        StringBuilder out = new StringBuilder();
        for (int i = 0, j; i < s.length(); i = j) {
            for (j = i; j < s.length() && s.charAt(j) == s.charAt(i); ) j++;
            out.append(j - i).append(s.charAt(i));
        }
        return out.toString();
    }

    static String decode(String s) {
        StringBuilder out = new StringBuilder();
        int n = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) n = n * 10 + c - '0';
            else { out.append(String.valueOf(c).repeat(n)); n = 0; }
        }
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encode("AAAB"), "3A1B");
        check(decode("12A1B"), "AAAAAAAAAAAAB");
        System.out.println("RunLengthCodec: ok");
    }
}
