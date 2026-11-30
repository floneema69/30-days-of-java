package com.thirtydaysofthejava.day26;

import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jourRendu = sc.nextInt();
        int moisRendu = sc.nextInt();
        int anneeRendu = sc.nextInt();
        int jourPrevu = sc.nextInt();
        int moisPrevu = sc.nextInt();
        int anneePrevu = sc.nextInt();
        sc.close();

        int amende = 0;
        if (anneeRendu > anneePrevu) {
            amende = 10000;
        } else if (anneeRendu == anneePrevu) {
            if (moisRendu > moisPrevu) {
                amende = 500 * (moisRendu - moisPrevu);
            } else if (moisRendu == moisPrevu && jourRendu > jourPrevu) {
                amende = 15 * (jourRendu - jourPrevu);
            }
        }
        System.out.println(amende);
    }
}
