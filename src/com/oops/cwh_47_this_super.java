package com.oops;

class EkClass{
    int a;

    public int getA() {
        return a;
    }

    EkClass(int a){
        this.a = a;

    }
    public int returnone(){
        return a;
    }
}
class DoClass extends EkClass{
    DoClass(int c){
        super(c);
        System.out.println("Mai ak constructor hu");
    }
}

public class cwh_47_this_super {
    public static void main(String[] args) {
        EkClass e = new EkClass(75);
        DoClass d = new DoClass(5);
        System.out.println(e.getA());
    }
}
