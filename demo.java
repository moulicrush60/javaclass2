import java.util.Scanner;
class demo{
    public static void main(String[]args){
        int a = 30;
        int b = 10;
        System.out.print("before swaping");
        System.out.println("a:" +a);
        System.out.println("b:" +b);
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println("After swaping");
        System.out.println("a:" +a);
        System.out.println("b:" +b);
    }
} 