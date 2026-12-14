import java.util.*;

/** Hexadecimal encoding of text. For learning only, not for protecting real data. */
public class HexCodec {
    static String encode(String s) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) out.append(String.format("%02x", (int) c));
        return out.toString();
    }

    static String decode(String s) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i += 2) out.append((char) Integer.parseInt(s.substring(i, i + 2), 16));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encode("Hi"), "4869");
        check(decode("4869"), "Hi");
        System.out.println("HexCodec: ok");
    }
}
