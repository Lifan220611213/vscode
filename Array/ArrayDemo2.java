package Array;
import java.util.Scanner;

public class ArrayDemo2 {
    public static void main(String[] args) {
        //1.目标：掌握数组的另一种定义方式：动态初始化数组
        inputScore();
    }

    public static void inputScore(){
        double[] scores = new double[8];
        Scanner sc = new Scanner(System.in);
        //scores = [0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0]  默认初始化数组
        //           0    1    2    3    4    5    6    7

        //2.录入8名学生的成绩，存入数组中
        for(int i = 0;i < scores.length;i ++){
            System.out.println("请输入第"+(i+1)+"个学生的成绩");
            scores[i] = sc.nextDouble();  //向数组内输入分数
        }

        //3.遍历数组，统计总分，统计最高分，统计最低分。
        double allScore = scores[0];
        double maxScore = scores[0];
        double miniScore = scores[0];
        for(int i = 1;i < scores.length;i ++){
            double score = scores[i];
            allScore += score;
            
            if(score > maxScore){
                maxScore = score;
            }

            if(score < miniScore){
                miniScore = score;
            }

        }
        System.out.println("平均分："+ allScore / scores.length); 
        System.out.println("最高分："+ maxScore); 
        System.out.println("最低分："+ miniScore); 
    }
}
