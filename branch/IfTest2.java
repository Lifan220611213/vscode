package branch;
import java.util.Scanner;
public class IfTest2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("摄像头捕捉到的信号：");
        String signal = sc.next();
        //完成自动汽车驾驶程序的书写，已便可以根据红绿灯状态正确行使
        test1(signal);
    }

    public static void test1(String lightSignal){

  
        if ("red".equals(lightSignal)){
            System.out.println("红灯亮，停止");
        }else if("yellow".equals(lightSignal)){
            System.out.println("黄灯亮，准备");
        }else if("green".equals(lightSignal)){
            System.out.println("绿灯亮，前进");
        }else {
            System.out.println("灯泡故障，小心通行！");
        }
    }
}
