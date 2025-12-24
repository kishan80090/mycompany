/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

public class Continue {
    public static void main(String[] args){
        int arr[]={1,2,3,-4,-6,7,9};
        for(int i=0;i<arr.length;i++){
            if(i<0){
               continue;
            }
    if(i==0){
    break;
    }
    System.out.print(i+" ");
        }
    }
}
