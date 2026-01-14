package demo;
import java.util.Scanner;

public class Test1 {
    public static void main(String[] args){
        //简易计算器
        System.out.println("请输入两位数字：");
        Scanner sc = new Scanner(System.in);
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();
        System.out.println("请输入运算符：('+') ('-') ('*') ('/')");
        String operator = sc.next();
        calculate(num1,num2,operator);
        sc.close();
    }

    public static void calculate(double a,double b,String operator1){
        switch(operator1){
            case"+":
            System.out.println(a + b);
            break;
            case"-":
            System.out.println(a - b);
            break;
            case"*":
            System.out.println(a * b);
            break;
            case"/":
            System.out.println(a / b);
            default:
            System.out.println("计算机如果有误！");
        }
    }
}
