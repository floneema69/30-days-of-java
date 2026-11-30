package com.thirtydaysofthejava.day28;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        List<String> prenoms = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            String prenom = sc.next();
            String email = sc.next();

            if (email.matches(".+@gmail\\.com")) {
                prenoms.add(prenom);
            }
        }
        sc.close();

        prenoms.sort(String::compareTo);

        for (String prenom : prenoms) {
            System.out.println(prenom);
        }
    }
}
