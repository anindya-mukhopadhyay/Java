package com.oops;
class MyMainEmployee{
    private String name;
    private int id;

    public MyMainEmployee(){
        id = 16;
        name = "Your Name";
    }

    public MyMainEmployee(String myName,int myId){
        id = myId;
        name = myName;
    }

    public String getName(){return name;}
    public void setName(String n){this.name=n;}

    public int getId(){return id;}
    public void setId(int i){this.id=i;}
}
public class cwh_42_constructors {
    public static void main(String[] args) {
        MyMainEmployee Ani = new MyMainEmployee("anikesh",77);
        //MyMainEmployee Ani = new MyMainEmployee();
//        Ani.setName("Ani");
//        Ani.setId(100);
        System.out.println(Ani.getName());
        System.out.println(Ani.getId());


    }
}
