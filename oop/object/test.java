package oop.object;

public class test {
    public static void main(String[]args){
    //目标，学会创建对象。
    //创建对象的格式：类名  对象名 = new 类名();
    Star s1 = new Star(); 
    s1.name = "赵丽颖";
    s1.age = 36;
    s1.gender = "女";
    s1.height = 165.0;
    s1.weight = 44.6;
    System.out.println(s1.name);
    System.out.println(s1.age);
    System.out.println(s1.gender);
    System.out.println(s1.height);
    System.out.println(s1.weight);
    System.out.println("===========================");
    //创建对象
    Star s2 = new Star(); 
    s2.name = "杨幂";
    s2.age = 38;
    s2.gender = "女";
    s2.height = 171.5;
    s2.weight = 52.5;
    System.out.println(s2.name);
    System.out.println(s2.age);
    System.out.println(s2.gender);
    System.out.println(s2.height);
    System.out.println(s2.weight);
    }
}