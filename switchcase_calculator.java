import java.util.Scanner;
class Switchcase{
public static void add (double d1 ,double d2){
     System.out.println(d1+d2);
}
public static void sub(double d1,double d2){
     System.out.println(d1-d2);
}
public static void prod(double d1,double d2){
     System.out.println(d1*d2);
}
public static void div(double d1,double d2){
     System.out.println(d1/d2);
}
public static void rem(double d1,double d2){
     System.out.println(d1%d2);
}
     public static void main(String [] args){
          Scanner sc=  new Scanner(System.in);
          System.out.println("provide the first number :");
          double num1=sc.nextDouble();
          System.out.println("provide the second number :");
          double num2=sc.nextDouble();
          System.out.println("choose the symbole +,-,*,/,%");
          char ch=sc.next().charAt(0);
     switch (ch){
     case'+':add (num1,num2);
     break;

     case'-':sub(num1,num2);
     break;

     case'*':prod(num1,num2);
     break;

     case'/':div(num1,num2);
     break;

     case'%':rem(num1,num2);
     break;

     }
     }
}