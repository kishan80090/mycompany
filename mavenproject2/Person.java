
package com.mycompany.mavenproject2;
 
public class Person {
   String name,address;
   String mobile;
   public Person(String name,String address,String mobile){
       this.name=name;
       this.address=address;
       this.mobile=mobile;
   }
   @Override
   public String toString(){
       return "Name : "+name+",address : "+address+",mobile : "+mobile;
   }
}
