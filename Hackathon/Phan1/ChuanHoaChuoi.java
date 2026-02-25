package Hackathon.Phan1;

import java.awt.desktop.SystemSleepEvent;
import java.util.Scanner;

import java.util.Scanner;

public class ChuanHoaChuoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        StringBuilder sb = new StringBuilder();
        boolean needSpace = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isWhitespace(c)) {
                if (sb.length() > 0) needSpace = true;
                continue;
            }

            if (needSpace) {
                sb.append(' ');
                needSpace = false;
            }

            boolean startWord = (sb.length() == 0 || sb.charAt(sb.length() - 1) == ' ');

            if (Character.isLetter(c)) {
                if (startWord) sb.append(Character.toUpperCase(c));
                else sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }

        System.out.println(sb.toString());
    }
}



