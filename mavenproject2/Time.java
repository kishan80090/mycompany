/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;
import java.util.Scanner;
 class Time {
    int hour, minute;
    Scanner sc = new Scanner(System.in);
    public Time() {
        System.out.print("Enter the Hour :");
        hour = sc.nextInt();
        System.out.print("Enter the Minute :");
        minute = sc.nextInt();
    }
       public Time(int h, int m) {
        hour = h;
        minute = m;
    }
        @Override
        public String toString() {
      
        if (hour < 0 || hour > 23) {
           return ("Hour Error " + hour);
           
        }
        if (minute < 0 || minute > 59) {
            return ("Minute Error " + minute);
          
        }
        if (hour >= 13) {
           return (String.format("0%d:0%d PM", hour - 12, minute));
            
        }
        if (hour <= 11) {
           return (String.format("0%d:0%d AM", hour, minute));
           
        }
        if (hour == 12) {
            return (String.format("12:%d PM", minute));
        }
        return null;
}
    public static void main(String[] args) {
        Time t1=new Time();
        System.out.print(t1);
    }
 }