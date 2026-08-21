package in.princecreates.urlshortener.util;

public class Base62Encoder {

    private static final String CHARACTERS =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private static final int BASE = CHARACTERS.length();

    public static String encode(long number) {

        if (number == 0) {
            return String.valueOf(CHARACTERS.charAt(0));
        }

        StringBuilder result = new StringBuilder();

        while (number > 0) {

            int remainder = (int) (number % BASE);

            result.append(CHARACTERS.charAt(remainder));

            number = number / BASE;
        }

        return result.reverse().toString();
    }
}