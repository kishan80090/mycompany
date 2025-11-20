/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;
import java.util.Scanner;
public class Bank{
    Person customer;
    String account_no;
    int balance;
    Scanner scanner;
    public Bank(Person customer,String account_no,int balance){
        this.customer=customer;
        this.account_no=account_no;
        this.balance=balance;
        scanner=new Scanner(System.in);
    }
    public void deposit(){
        System.out.println("Enter the deposit balance : ");
        int amount=Integer.parseInt(scanner.nextLine());
        if(amount>=0){
            balance=amount+balance;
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
                System.out.println("Not withdraw you balance");
            }
        }else{
            System.out.println("Not balance available");
        }
    }
    public String getBalance()
    {
        return "" + balance;
    }
    @Override
    public String toString(){
//        String output=String.format("Customer : %s , Account (%s) , Balance (%s)",customer,account_no,balance);
//        return output;
return "customer "+customer+" ,account "+account_no+",balance : "+balance;
    }
    public static void main(String[] args){ 
        Bank b1=new Bank(new Person("Roshan","Varanasi","3426542398"),"256314",1000);
        System.out.println(b1);
        b1.deposit();
//        System.out.println(b1);
        b1.withdraw();
        
        System.out.println("Total Balance : "+b1.getBalance());
    }
}
