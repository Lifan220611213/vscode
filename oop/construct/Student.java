package oop.construct;

public class Student {
    String name;
    int age;
    char sex;
    //1.无参构造器
    //构造器：是一种特殊的方法，不能写返回值类型，名称必须是类名，就是构造器
    public Student(){
        System.out.println("====================");
    }

    //2.有参构造器
    public Student(String n){
        System.out.println("啥玩意");
    }

    public Student(String n,int a,char s){
        name = n;
        age = a;
        sex = s;
    }

    public void cala(){
        System.out.println(age+18);
    }
}