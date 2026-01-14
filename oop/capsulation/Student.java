package oop.capsulation;

public class Student {
    //如何隐藏：使用private(私有)关键字修饰成员变量，就只能在本类中被直接访问
    String name;
    private int age;
    private double chinese;
    private double math;
    //2.如何暴露(合理暴露):使用public修饰(公开)的get和色图方法合理暴露
    // 成员变量的取值和赋值
    public void setAge(int age){ //给年龄赋值
        if(age > 0 && age < 200){
            this.age = age;
        }else {
            System.out.println("年龄为非法数据！");
        }
    }
   
    public int getAge(){
        return age;
    }

    public void printAllScore(){  //为年龄赋值
      System.out.println(name+"的总成绩是："+
        
      
      (chinese+math));
   }

   public void printAverageScore(){
      System.out.println(name+"的平均成绩是:"+
      (chinese+math) / 2);
   }
}

