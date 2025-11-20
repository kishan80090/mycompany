package com.mycompany.mavenproject2;
import java.util.Scanner;
public class propercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name");
        String pcase = "";
        String name = sc.nextLine().trim().toLowerCase();
        String[] names = name.split(" ");
        int n = names.length;
        for (int i = 0; i <= n - 1; i++) {
            String s1 = names[i].substring(0, 1);
            s1 = s1.toUpperCase();
            String s2 = names[i].substring(1);
            pcase += s1 + s2 + " ";
        }
        System.out.println(pcase);
    }
}