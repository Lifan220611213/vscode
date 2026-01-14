package oop.javabean;

public class StudentOperator {
    //必须拿到学生对象
    private Student s;  //用于记一个学生对象。 null
    public StudentOperator(Student s){
        this.s = s;
    }
    //提供方法：打印学生对象的总成绩
    public void prinTotalScore(){
        System.out.println( s.getName() + "的总成绩是："+ 
        (s.getChinese() + s.getMath()));
    }

    //提供方法：打印学生的平均成绩
    public void printAverageScore(){
        System.out.println(s.getName() + "的平均成绩是："+(s.getChinese() + s.getMath()) / 2);
    }
}
