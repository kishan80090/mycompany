/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

public class Overloading {
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    float add(float a,int b,int c){
        return a+b+c;
    }
     double add(double a,int b,int c){
        return a+b+c;
    }
     int mul(int a, int b){
         return a*b;
     }
      int mul(int a, int b,int c){
         return a*b*c;
     }
        float mul(float a, int b,int c){
         return a*b*c;
     }
     double mul(double a,int b,int c){
         return a*b*c;
     }
    public static void main(String[] args){
        Overloading o=new Overloading();
        System.out.println("Two value add : "+o.add(1, 2));
        System.out.println("Three value add : "+o.add(1, 2, 3));
        System.out.println("Float value add : "+o.add((float)1, 2, 3));
        System.out.println("double value add : "+o.add((double)1,2,3));
        System.out.println("Multiply Value");
        System.out.println("Two mul value : "+o.mul(1, 2));
        System.out.println("Three mul value : "+o.mul(1, 2,3));
        System.out.println("float mul value : "+o.mul((float)1, 2,3));
        System.out.println("double mul value : "+o.mul((double)1, 2, 3)); 
    }
}
