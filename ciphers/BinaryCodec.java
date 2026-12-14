import java.util.*;

/** Eight-bit binary encoding of text. For learning only, not for protecting real data. */
public class BinaryCodec {
    static String encode(String s) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) out.append(String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0'));
        return out.toString();
    }

    static String decode(String s) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i += 8) out.append((char) Integer.parseInt(s.substring(i, i + 8), 2));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encode("A"), "01000001");
        check(decode("01000001"), "A");
        System.out.println("BinaryCodec: ok");
    }
}
