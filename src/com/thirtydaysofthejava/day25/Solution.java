package com.thirtydaysofthejava.day25;

import java.util.Scanner;

public class Solution {

    static boolean estPremier(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for (int t = 0; t < T; t++) {
            int n = sc.nextInt();
            if (estPremier(n)) {
                System.out.println("Prime");
            } else {
                System.out.println("Not prime");
            }
        }
        sc.close();
    }
}
