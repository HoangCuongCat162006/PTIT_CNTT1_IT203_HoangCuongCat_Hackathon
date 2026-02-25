package Hackathon.Phan1;

import java.util.Scanner;
import java.util.Scanner;

public class KiemTraEmailHopLe {
    static boolean isValidEmail(String s) {
        if (s == null || s.length() == 0) return false;

        int atIndex = -1;
        int atCount = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isWhitespace(c)) return false;
            if (c == '@') {
                atCount++;
                atIndex = i;
            }
        }

        if (atCount != 1) return false;
        if (atIndex == 0 || atIndex == s.length() - 1) return false;

        int dotIndex = -1;
        for (int i = atIndex + 1; i < s.length(); i++) {
            if (s.charAt(i) == '.') {
                dotIndex = i;
                break;
            }
        }

        if (dotIndex == -1) return false;
        if (dotIndex == atIndex + 1) return false;
        if (dotIndex == s.length() - 1) return false;
        if (s.charAt(dotIndex - 1) == '.' || s.charAt(dotIndex + 1) == '.') return false;

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        if (isValidEmail(s)) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }
    }
}