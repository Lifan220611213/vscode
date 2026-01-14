package oop.staticfield;

public class Test2 {
    public static void main(String[] args){
        //每创建一个对象就会调用构造器
        new User();
        new User();
        new User();
        new User();
        System.out.println(User.count);
    }
}

