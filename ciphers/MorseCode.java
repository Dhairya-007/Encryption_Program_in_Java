import java.util.*;

/** Morse code for A-Z, letters separated by spaces. For learning only, not for protecting real data. */
public class MorseCode {
    static final String[] CODE = (".- -... -.-. -.. . ..-. --. .... .. .--- -.- .-.. -- -. --- .--. --.- .-. ... - ..- ...- .-- -..- -.-- --..").split(" ");

    static String encode(String s) {
        StringBuilder out = new StringBuilder();
        for (char c : s.toCharArray()) out.append(out.length() == 0 ? "" : " ").append(CODE[c - 'A']);
        return out.toString();
    }

    static String decode(String s) {
        StringBuilder out = new StringBuilder();
        for (String p : s.split(" ")) out.append((char) ('A' + Arrays.asList(CODE).indexOf(p)));
        return out.toString();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(encode("SOS"), "... --- ...");
        check(decode("... --- ..."), "SOS");
        System.out.println("MorseCode: ok");
    }
}
