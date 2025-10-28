package com.oops;

class Employee1{
    int id;
    String name;
    int salary;
    public void printdetails(){
        System.out.println("My ID is "+ id);
        System.out.println("My name is "+ name);
    }

    public int getSalary() {
        return salary;
    }
}
public class  cwh_38_customclass {
    public static void main(String[] args) {
        System.out.printf("This is custom class\n");
        Employee1 Anindya = new Employee1(); //instantating nee emp object
        Employee1 John = new Employee1();
        //setting Attributes
        Anindya.id =10;
        Anindya.salary = 30;
        Anindya.name = "Anindya Mukhopadhyay";

        John.id = 11;
        John.salary = 20;
        John.name = "John Sines";

        //Printing Attributes
        //Anindya.printdetails();
        John.printdetails();
        int salary = John.salary;
        System.out.println("Salary is: " + salary);
//        System.out.println(Anindya.id);
//        System.out.println(Anindya.name);

    }

}
