package org.example;

public class Methods {

    static String[] tests = {
            "logintest,pass",
            "logintest,fail",
            "PaymentTest,pass",
            "BadlineNoComma",
           // "searchtest,invalid"
    };

    public static void breakdown() {
        for (String test : tests) {
            System.out.println(test.replace(",", " : "));
        }
    }


    public static int passCount() {
        int pass = 0;

        for (String test : tests) {
            if (test.endsWith("pass")) {
                pass++;
            }
        }
        return pass;
    }

    public static int failCount() {
        int fail = 0;

        for (String test : tests) {
            if (test.endsWith("fail")) {
                fail++;
            }
        }
        return fail;
    }

    public static int invalidCount() {
        int invalid = 0;

        for (String test : tests) {
            if (!test.endsWith("pass") && !test.endsWith("fail")) {
                invalid++;
            }
        }
        return invalid;
    }

    public static int totalValid() {
        return passCount() + failCount();
    }
}
