package loop;
import java.util.Scanner;
public class ForTest2 {
    public static void main(String[] args){
        System.out.println("\"请输入要累加的最大值：");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int totalSum = sum(n);
        int oddsum = sum2(n);
        System.out.println("1到" + n + "的累加值为"+ totalSum);
        System.out.println("1到" + n + "的奇数累加和：" + oddsum);
        sc.close();
    }

    public static int sum(int a){
        int result = 0;
        for(int i = 0;i <= a;i ++){
            result += i;
        }
        System.out.println(result);
        return result;
    }

    public static int sum2(int a){
        int result = 0;
        for(int i = 1;i <= a;i += 2){
            result += i;
        }
        System.out.println(result);
        return result;
    }
}
