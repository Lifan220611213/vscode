package oop.staticmethod;
 
public class Student {
    private double score;
    public static void print(){
        System.out.println("Hello World!");
        System.out.println("Hello World!");
        System.out.println("Hello World!");
    }

    //实例方法: 没有static修饰，属于对象持有
    public void printPass(){
        System.out.println(score >= 60 ? "通过了" : "挂科了！");
    }

    public void setScore(double score) {
        this.score = score;
    } 
}
 