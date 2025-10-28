package com.oops;

import java.awt.*;

class Cylinder {
    private int radius;
    private int height;

    public Cylinder(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }


    public double surfaceArea() {
        return 2 * 3.14 * radius * radius + 2 * 3.14 * radius * height;
    }
}

     class Rectangle{
        private int length;
        private int breadth;

        public Rectangle(int breadth, int length) {
            this.breadth = breadth;
            this.length = length;
        }

        public Rectangle() {
            this.length = 4;
            this.breadth = 5;


        }

        public int getLength() {
            return length;
        }

        public void setLength(int length) {
            this.length = length;
        }

        public int getBreadth() {
            return breadth;
        }

        public void setBreadth(int breadth) {
            this.breadth = breadth;
        }
    }

    public class cwh_44_ps09 {
        public static void main(String[] args) {

            Cylinder Mycylinder = new Cylinder(12,9);

//            Mycylinder.setRadius(10);
//            Mycylinder.setHeight(20);

        //problem 1
//        int h = Mycylinder.getHeight();
//        int r = Mycylinder.getRadius();
//        System.out.println(h);
//        System.out.println(r);
//        System.out.println("Height of Mycylinder is " + h);
//        System.out.println("Height of Mycylinder is " + r);
//        System.out.println(Mycylinder.getHeight());
//        System.out.println(Mycylinder.getRadius());



//            //problem 2
//            System.out.println(Mycylinder.surfaceArea());

            //problem 3
            //System.out.println(Mycylinder.surfaceArea());

            //problem 4
            Rectangle R = new Rectangle();
            System.out.println(R.getBreadth());
            System.out.println(R.getLength());
        }
    }

