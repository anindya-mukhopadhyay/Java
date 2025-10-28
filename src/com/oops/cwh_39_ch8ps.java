package com.oops;

class Employee
{
   int salary;
   String name;

    public int getSalary() {
         return salary;
    }
    public String getName() {
        return name;
    }
    public void setName(String n){
        name = n;
    }
}

class CellPhone
{
    public void ringing(){
        System.out.println("ringing...");
    }
    public void Vibrating(){
        System.out.println("Vibrating...");
    }
    public void CallFriend(){
        System.out.println("Calling Indro...");
    }
}

class Square{
    int side;
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4 * side;
    }
}

class Tommy{
    public void hit(){
        System.out.println("Hitting the Enemy ");
    }
    public void running(){
        System.out.println("Running from the Enemy ");
    }
    public void firing(){
        System.out.println("Firing in the Enemy ");
    }

}


public class cwh_39_ch8ps {
    public  static void main(String[] args) {
        /*
        //problem 1

        Employee harry = new Employee();
        harry.setName("Harry Potter");
        harry.salary = 1000;
        System.out.println(harry.getSalary());
        System.out.println(harry.getName());

        //problem 2
        CellPhone apple = new  CellPhone();
        apple.ringing();
        apple.Vibrating();
        apple.CallFriend();
        */

//        Square sq = new Square();
//        sq.side  = 5;
//        System.out.println(sq.area());
//        System.out.println(sq.perimeter());

       //Problem 5
        Tommy player1 = new Tommy();
        player1.hit();
        player1.firing();
        player1.running();




    }
}
