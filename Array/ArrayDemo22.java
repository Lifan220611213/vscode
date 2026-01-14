package Array;
import java.util.Scanner;

public class ArrayDemo22 {
    public static void main(String[] args) {
        test1();
    }

    public static void test1(){
        Scanner sc = new Scanner(System.in);
        double[] score = new double[8];
        for(int i = 0;i <= 7;i ++){
            double score1 = sc.nextDouble();
            score[i] = score1;
        }
        
        double sum = 0;
        for(int i = 0;i <= 7;i ++){
            sum += score[i];
        }
        System.out.println("平均分为："+sum / 8);
    
        double sum1 = score[0];
        System.out.println(sum1);
        for(int i = 1;i <= 7;i ++){
            if(sum1 >= score[i]){
                //break;  直接结束循环，循环不再执行！！
            }else if(sum1 < score[i]){
                sum1 = (int)score[i];
            }
        }
        System.out.println("最高分为："+sum1);
        
        double sum2 = score[0];
        for(int i = 1;i <= 7;i ++){
            if(sum2 < score[i]){
                //break;
            }else if(sum2 >= score[i]){
                sum2 = (int)score[i];
            }
        }
        System.out.println("最低分为："+sum2);
        sc.close();
    }
}
