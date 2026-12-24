package lab_1;
import java.util.Arrays;
import java.util.Scanner;

public class Arrays {
    Scanner scanner =new Scanner(System.in);

    public void Traversal(int []a){
        for(int i=0;i<a.length;i++)
            System.out.println("Index["+i+"]="+a[i]);

        public void reverseTraversal(int [] a ){
            for(int i=a.length-1; i>= 0;i -- )
                System.out.println("Index["+i+"]="+a[i]);

        }

        public void input(int []a){
            System.out.println("Enter "+a.length+"elements: ");
            for(int i=0; i<a.length;i++) { a[i]=scanner.nextInt();
            }
        }
    }


