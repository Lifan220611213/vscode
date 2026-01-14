package demo;
import java.util.Scanner;
public class AIITTest {
    //目标：完成健康计算器
    //1.先让用户输入个人信息，身高，体重，性别，年龄
    //2.根据个人信息，计算BMI指数（将数据交给一个独立方法计算并返回结果）
    //3.根据个人信息，计算BMR指数（将数据交给一个独立方法计算并返回结果）

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //将输入的参数赋值给某个变量再将变量传参给方法变量
        System.out.println("输入身高（米）：");
        double heightM = sc.nextDouble();
        System.out.println("输入体重（千克）：");
        double weightKg = sc.nextDouble();
        System.out.println("请输入性别：");
        String sex1 = sc.next();
        System.out.println("请输入年龄：");
        int age = sc.nextInt();
        double  resultBMI = calcBMI(heightM, weightKg);
        System.out.println(String.format("您的BMI指数是:%.2f\n", resultBMI));
        //println 仅用于"直接打印字符串/变量"，不支持格式化符号
        double resultBMR = calcBMR(heightM * 100,weightKg,sex1,age);
        //printf专门用于"格式化输出"
        System.out.printf("您的BMR指数是:%.2f\n", resultBMR);
    }

    public static double calcBMI(double height,double weight){
        if(height <= 0 || weight <= 0){
            System.out.println("身高或体重不能为0");
        }
        double BMI = weight / (height * height);
        return BMI;
    }

    public static double calcBMR(double height,double weight,String sex,int age){
        double bmr = 0;
        if (height <= 0 || weight <= 0) {
            System.out.println("错误：身高/体重不能为0或负数");
            return 0;
        }
        if ("男".equals(sex)) {
            bmr = 88.362 + (13.397 * weight) + (4.799 * height) - (5.677 * age);
        } else if ("女".equals(sex)) {
            bmr = 447.593 + (9.247 * weight) + (3.098 * height) - (4.330 * age);
        }
        return bmr;
    }
}
