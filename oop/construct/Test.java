package oop.construct;

public class Test {
    public static void main(String[] args) {
        //目标：认识类的构造器，搞清楚其特点和常见应用场景
        //构造器的特点：创建对象时，对象会立即自动调用构造器
        Student s1 = new Student();
        Student s2 = new Student("何佳怡是猪");

        Student t2 = new Student("何家宜宜",33,'男');
        System.out.println(t2.name);
        System.out.println(t2.age);
        System.out.println(t2.sex);
        t2.cala();
    }
}