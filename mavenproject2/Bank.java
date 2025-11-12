/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class Bank {
    Person customer;
    String account;
    int balance;
    Scanner scanner;
    public Bank(Person customer,String account,int balance){
        this.customer=customer;
        this.account=account;
        this.balance=balance;
        scanner=new Scanner(System.in);
    }
    public void deposit(){
        System.out.println("Enter the deposit Balance : ");
        int amount=Integer.parseInt(scanner.nextLine());
        if(amount>=0){
            balance=amount+balance;
        }else{
            System.out.println("Not deposit Balance");
        }
    }
    public void withdraw(){
        System.out.println("Enter the withdrawl balance : ");
        int amount=Integer.parseInt(scanner.nextLine());
        if(balance>=amount){
            if(amount>=0){
                balance=balance-amount;
            }else{
                System.out.println("Not withdrawl balance");
            }
        }else{
              System.out.println("Not balance Available");
              }
    }
    @Override
    public String toString(){
        String output=String.format("Customer: %s, Account (%s) , Balance (%s)",customer,account,balance);
        return output;
    }
    public static void main(){ 
        Bank b1=new Bank(new Person("Roshan","varanasi","9559717200"),"95682",500);
        System.out.println(b1);
        b1.deposit();
        System.out.println(b1);
        b1.withdraw();
        System.out.println(b1);
    }
}
