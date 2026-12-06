public class Main {

    static String reverse(String s) {
        if (s == null) {
            return null;
        }
        if (s.isEmpty()) {
            return "";
        }
        return reverse(s.substring(1)) + s.charAt(0);
    }

    static String reverseIt(String s) {
        if (s == null) {
            return null;
        }
        String ergebnis = "";
        while (!s.isEmpty()) {
            ergebnis = s.charAt(0) + ergebnis;
            s = s.substring(1);
        }
        return ergebnis;
    }

    static void printResult(String s) {
        IO.println("Eingabe:   " + s);
        IO.println("reverse:   " + reverse(s));
        IO.println("reverseIt: " + reverseIt(s));
        IO.println();
    }

    public static void main(String[] args) {
        printResult("hello");
        printResult("a");
        printResult("");
        printResult(null);
    }
}
