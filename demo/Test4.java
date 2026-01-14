package demo;

public class Test4 {
    public static void main(String[] args) {
        //目标：找出101-200之间的全部素数
        //1。遍历101-200
        for(int i = 101;i <= 200;i ++){
            //i=101 102 103 104...200
            //每遍历一个数字，判断这份数字是否为素数，是则输出。（独立功能独立方法）判断素数为独立功能
            if(isPrime(i)){
            System.out.println(i);
            }
        }
        //isPrime();
    }

    public static boolean isPrime(int num){
        //num =101
        //定义一个循环从2开始找到该数的一半，只要有一个数能整除num，num就不是素数
        //如果都没找到，那么num是素数
        for(int i = 2;i < num / 2 ;i ++){
            //i= 2 3 4 5 ...
            //2.判断num是否能被i整除，能则返回false，不能则返回true
            if(num % i == 0){
                return false;
            }
        }
        return true;//是素数
    }
}
