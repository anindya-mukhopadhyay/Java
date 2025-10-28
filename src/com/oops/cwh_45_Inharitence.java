package com.oops;

class base{
    int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        System.out.println("I am in base and setting x now");
        this.x = x;
    }


}

class Derived extends base{
    int y;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}


public class cwh_45_Inharitence {
    public static void main(String[] args) {
       //creating an object of base class
        base b = new base();
        b.setX(4);
        System.out.println(b.getX());

        //creating an object of derive class
        Derived d = new Derived();
        d.setX(50);
        System.out.println(d.getX());

//        Derived d = new Derived();
//        d.setY(50);
//        System.out.println(d.getY());


    }
}
