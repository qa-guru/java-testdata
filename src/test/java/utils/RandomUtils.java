package utils;

import java.security.SecureRandom;
import java.util.concurrent.ThreadLocalRandom;

public class RandomUtils {

    public static void main(String[] args) {
        System.out.println(getRandomString(8));
        System.out.println(getRandomEmail());
        System.out.println(getRandomInt(333, 888));
        System.out.println(getRandomPhoneExtended());
        System.out.println(getRandomGender());

    }


   public static String getRandomString(int len) {
//        String AB = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        String AB = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

        SecureRandom rnd = new SecureRandom();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < len; i++)
            result.append(AB.charAt(rnd.nextInt(AB.length())));

        return result.toString();
    }

    public static String getRandomEmail() {
        return getRandomString(8) + "@" + getRandomString(8) + ".com";
    }

    // Bad practice
//    public static String getRandomNumber(int len) {
//        String AB = "0123456789";
//
//        SecureRandom rnd = new SecureRandom();
//        StringBuilder result = new StringBuilder();
//
//        for (int i = 0; i < len; i++)
//            result.append(AB.charAt(rnd.nextInt(AB.length())));
//
//        return result.toString();
//    }

    public static int getRandomInt(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    public static String getRandomIntAsString(int min, int max) {
        return getRandomInt(min, max) + "";
    }

    // +3 (263) 253 - 66 - 12
    public static String getRandomPhoneExtended() {
//        return "+" + getRandomInt(1, 9) + " (" ....

//        String.format("Hello, %s!", "username"); -> "Hello, username!";
//        String.format("Hello, %s %s!", "Alex", "Egorov"); -> "Hello, Alex !";
//        String.format("Hello, %s %s %s!", "Alex", "Egorov"); -> "Hello, Alex !";

        return String.format("+%s (%s) %s - %s - %s", getRandomInt(1, 9), getRandomInt(111, 999),
                getRandomInt(111, 999), getRandomInt(11, 99), getRandomInt(11, 99));
    }

//    public static String getRandomGender() {
//       String[] genders = {"Male", "Female", "Other"};
//
//       int randomInt = getRandomInt(0, 2);
//
//       return genders[randomInt];
//    }



    public static String getRandomGender() {
        String[] genders = {"Male", "Female", "Other"};

        String randomGender = getRandomItemFromStringArray(genders);

        return randomGender;
    }

    public static String getRandomItemFromStringArray(String[] stringArray) {
        int arrayLength = stringArray.length - 1;
        int randomInt = getRandomInt(0, arrayLength);

        return stringArray[randomInt];
    }
}
