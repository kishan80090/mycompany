/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;
public class EmailValidation {
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter the Email : ");
        String email=sc.nextLine();
        String regex = "^[a-z][a-z0-9]*@gmail\\.com$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        if (matcher.matches()) {
            System.out.println("Valid Email!");
        } else {
            System.out.println("Invalid Email!");
        }
    }
}
