package eas2024;
public class SoalNo4 {
    public static void main(String[] args) {
        char[] kata1 = {'U', 'T', 'E', 'P'};
        char[] kata2 = {'S', 'A', 'M', 'S'};
        char[] kata3 = {'K', 'A', 'Y', 'A', 'K'};

        System.out.println("Apakah kata " + new String(kata1) + " Palindrom? " + p(kata1, 0, kata1.length - 1));
        System.out.println("Apakah kata " + new String(kata2) + " Palindrom? " + p(kata2, 0, kata2.length - 1));
        System.out.println("Apakah kata " + new String(kata3) + " Palindrom? " + p(kata3, 0, kata3.length - 1));
    }

    public static boolean p(char[] s, int i, int f) {
        if (i < f) {
            if (s[i] == s[f]) {
                return p(s, i + 1, f - 1);
            } else {
                return false;
            }
        } else {
            return true;
        }
    }
}
