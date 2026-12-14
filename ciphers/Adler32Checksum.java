import java.util.*;

/** Adler-32 checksum. For learning only, not for protecting real data. */
public class Adler32Checksum {
    static long adler(String s) {
        long a = 1, b = 0;
        for (char c : s.toCharArray()) { a = (a + c) % 65521; b = (b + a) % 65521; }
        return b << 16 | a;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Long.toHexString(adler("Wikipedia")), "11e60398");
        System.out.println("Adler32Checksum: ok");
    }
}
