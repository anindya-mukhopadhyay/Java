package com.oops;

class Base1{
    Base1(){
        System.out.println("I am a constructor");
    }
    Base1(int a){
        System.out.println("I am a overloaded constructor with value of a is "+a );
    }

}

class Derived1 extends Base1{
    Derived1(){
        super(0);
        System.out.println("I am a Derive class constructor");
    }
    Derived1(int a,int b){
        super(a);
        System.out.println("I am a derived overloaded constructor with value of b is "+b);
    }

}
class ChildofDerived1 extends Derived1{
    ChildofDerived1(){
        System.out.println("I am a ChildofDerived1 constructor");
    }
    ChildofDerived1(int a,int b,int c){
        super(a,b);
        System.out.println("I am a derived overloaded constructor with value c is  "+c);
    }
}

public class cwh_46_constractor_in_inharitence {
    public static void main(String[] args) {
        //Base1 b = new Base1();
        //Derived1 d = new Derived1(1,2);
        ChildofDerived1 c =  new ChildofDerived1(10,11,15);
        
    }
}
