/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class Account {
    Person1 customer;
    String account_no;
    int balance;
    Scanner scanner;
    public Account(Person1 customer,String account_no, int balance){
        this.customer=customer;
        this.account_no=account_no;
        this.balance=balance;
        scanner = new Scanner(System.in);
    }
    public void deposit(){
        System.out.println("Enter the Deposit balance : ");
        int amount=Integer.parseInt(scanner.nextLine());
        if(amount>=0){
            balance=balance+amount;
        }else{
            System.out.println("Not deposit balance");
        }
    }
    public void withdraw(){
        System.out.println("Enter the withdraw balance : ");
        int amount=Integer.parseInt(scanner.nextLine());
        if(balance>=amount){
            if(amount>=0){
                balance=balance-amount;
            }else{
                System.out.println("Not balance withdraw");
            }
        }else{
            System.out.println("Not balance Available");
        }
    }
    @Override
    public String toString(){
        String output=String.format("Customer %s , Account_no %s , Balance %s",customer,account_no,balance);
        return output;
    }
    public static void main(String[] args) {
        Account ac=new Account(new Person1("Kishan","19","Varanasi","9559717200","221314"),"4582365",1000);
        System.out.println(ac);
        ac.deposit();
        System.out.println(ac);
        ac.withdraw();
        System.out.println(ac);
    }
}
