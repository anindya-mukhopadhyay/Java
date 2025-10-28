package com.oops;
class MyEmployee{
    private  int id;
    private String name;

    public String getName() {
        return name;
    }
    public void setName(String n) {
        this.name = n;
    }
    public void setId(int i) {
        this.id= i;
    }
    public int getId() {
        return id;
    }

}
public class cwh_40_ch9 {
    public static void main(String[] args) {
        MyEmployee Anindya = new MyEmployee();
//        Anindya.name = "Anindya Mukhopadhyay";
//        Anindya.id = 1;
        //due to private access modifier
        Anindya.setName("Anindya Mukhopadhyay");
        System.out.println(Anindya.getName());
        Anindya.setId(100);
        System.out.println(Anindya.getId());

    }
}
