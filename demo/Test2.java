package demo;
import java.util.Random;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        guess();
    }

    public static void guess(){
        //1.生成随机数  不需要导入包
        //Math.random()返回[0,1)的随机小数
        //(int)Math.random() * 100 ==>[0,100)的整数 ==>[0,99) + 1 ==> [1,100]
        //int num = (int)(Math.random() * 100) + 1;
        //System.out.println(num);

        System.out.println("请输入猜测的数字：[1-100]");
        Random r = new Random();//得到一个随机数对象
        int luckNumber = r.nextInt(100) + 1;//[0,99) + 1 ==> [1,100]
        Scanner sc = new Scanner(System.in);  
        while (true){
            int num = sc.nextInt();
            if(num > luckNumber){
                System.out.println("大了");
            }else if(num <luckNumber){  //不要少了else分支
                System.out.println("小了");
            }else {
                System.out.println("恭喜你猜对了" + luckNumber);
                break;
            }
        }
        sc.close();
    }
}
