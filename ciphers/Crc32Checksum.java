import java.util.*;

/** Bitwise CRC-32 checksum. For learning only, not for protecting real data. */
public class Crc32Checksum {
    static long crc(String s) {
        int r = -1;
        for (char c : s.toCharArray()) {
            r ^= c;
            for (int i = 0; i < 8; i++) r = r >>> 1 ^ (0xEDB88320 & -(r & 1));
        }
        return ~r & 0xFFFFFFFFL;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Long.toHexString(crc("123456789")), "cbf43926");
        System.out.println("Crc32Checksum: ok");
    }
}
