package lab_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Arrayss arr =new Arrayss();
        //numbers={1,2,3,4,5,6,7,8};
        int []num=new int[8];

        arr.input(num);
        arr.Traversal(num);


    }
