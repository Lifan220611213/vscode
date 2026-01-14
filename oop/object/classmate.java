package oop.object;
//封装思想：把数据和对数据的的处理放到同一个类
public class classmate {
   String name;
   double chineseGrade;
   double mathGrade;

   public void printAllScore(){
      System.out.println(name+"的总成绩是："+
         (chineseGrade+mathGrade));
   }

   public void printAverageScore(){
      System.out.println(name+"的平均成绩是:"+
      (chineseGrade+mathGrade) / 2);
   }
}

