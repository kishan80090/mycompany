/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;


public class Person1 {
    String name,age,address,mobile,pin_code;
    public Person1(String name,String age,String address,String mobile,String pin_code){
        this.name=name;
        this.age=age;
        this.address=address;
        this.mobile=mobile;
        this.pin_code=pin_code;
    }
    public String toString(){
        return "Name : "+name+",Age : "+age+",Address : "+address+",Mobile : "+mobile+",Pin_Code : "+pin_code;
    }
}
