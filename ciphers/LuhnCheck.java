import java.util.*;

/** Luhn checksum used by card numbers. For learning only, not for protecting real data. */
public class LuhnCheck {
    static boolean valid(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int d = s.charAt(s.length() - 1 - i) - '0';
            if (i % 2 == 1 && (d *= 2) > 9) d -= 9;
            sum += d;
        }
        return sum % 10 == 0;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(valid("79927398713"), true);
        check(valid("79927398710"), false);
        System.out.println("LuhnCheck: ok");
    }
}
