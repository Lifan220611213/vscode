package branch;
import java.util.Scanner;
public class ifDemo1 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("请输入年龄：");
        int age1 = sc.nextInt();
        test1(age1);
        System.out.println("请输入转账额度：");
        double money1 = sc.nextDouble();
        test2(money1);
        test3();
    }
    //单分支结构
    public static void test1(int age){
        if(age > 18){
            System.out.println("可以上网");
        }
        //注意：如果if语句中只有一行代码，大括号可以省略
        //独立语句，不管if条件是否满足都会执行
        System.out.println("洗洗睡吧");
    }

    public static void test2(double money){
        if(money <= 80){
            System.out.println("转账成功");
        }else{
            System.out.println("余额不足");
        }    
    }

    public static void test3(){
        //根据打分评级
        System.out.println("输入分数：");
        Scanner sc = new Scanner (System.in);
        int score = sc.nextInt();
        if(score >= 90 && score <= 100){
            System.out.println("A");
        }else if(score >=80 && score <=90){
            System.out.println("B");
        }else if(score >=70 && score <=80){
            System.out.println("C");
        }else if(score >=60 && score <=70){
            System.out.println("D");
        }else if(score <=60){
            System.out.println("E");
        }else {
            System.out.println("分数输入有误");
        }
    }
}
 