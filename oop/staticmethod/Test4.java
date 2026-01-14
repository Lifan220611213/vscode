package oop.staticmethod;

public class Test4 {
    // 静态变量
    public static int count = 100;
    // 静态方法
    public static void printHelloWorld2() {
        System.out.println("HelloWorld");
    }
    // 实例变量,属于对象
    private String name;
    public static void main(String[] args){
        //目标：搞清楚静态方法，实例方法访问的几点注意事项
    }

    // 1. 静态方法中可以直接访问静态成员，不可以直接访问实例成员。

    public static void printHelloWorld(){
        System.out.println(count);
        printHelloWorld2();
        Test4 t = new Test4();
        System.out.println(t.name);  //访问实例变量，报错
    }

    // 实例方法中既可以直接访问静态成员，也可以直接访问实例成员。
    // 实例方法中可以出现this关键字，静态方法中不可以出现this关键字。

    
}
