package com.shravani.strings;

// Q33: All interleavings of two strings (keep each string's own order)
public class AllInterleavings {

    static void interleave(String a, String b, String result) {
        if (a.isEmpty() && b.isEmpty()) {
            System.out.println(result);
            return;
        }
        if (!a.isEmpty()) interleave(a.substring(1), b, result + a.charAt(0));
        if (!b.isEmpty()) interleave(a, b.substring(1), result + b.charAt(0));
    }

    public static void main(String[] args) {
        String a = "WX", b = "YZ";
        System.out.println("The given strings are: " + a + "  " + b);
        System.out.println("The interleavings strings are:");
        interleave(a, b, "");
    }
}
