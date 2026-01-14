package demo;
import java.util.Random;

public class ArrayTest6 {
    public static void main(String[] args) {
      //目标：完成数字华容道的初始化和随机乱序    
      start(4);
    }
    
    public static void start(int n) {
        //1.定义一个二维数组来存储数字列表
        int[][] arr = new int[n][n];
        //2.遍历二维数组，给二维数组赋值
        int count = 1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = count ++;
            }
        }
        //调用方法
        printArray(arr);
        randomizeArray2(arr);
    }
    
    //此方法仅适用于规则方阵
    public static void randomizeArray(int[][] arr){
        int rows = arr.length;
        //交换次数为数组元素个数，行*列
        for (int i = 0; i < rows * arr[0].length; i++) {
            int index1 = (int)(Math.random() * arr.length);
            int index2 = (int)(Math.random() * arr[index1].length);
            int index3 = (int)(Math.random() * arr.length);
            int index4 = (int)(Math.random() * arr[index3].length);
            int temp = arr[index1][index2];
            arr[index1][index2] = arr[index3][index4];
            arr[index3][index4] = temp;
        }

        System.out.println("随机输出：");

        for (int i = 0; i < arr.length; i++) {        

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    } 

    //方案 2：更严谨的乱序（支持不规则数组，乱序更均匀）
    public static void randomizeArray2(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                int indexi = (int)(Math.random() * arr.length);
                int indexj = (int)(Math.random() * arr[indexi].length);
                int temp = arr[i][j];
                arr[i][j] = arr[indexi][indexj];
                arr[indexi][indexj] = temp;
            }
        }

        System.out.println("随机输出：");

        for (int i = 0; i < arr.length; i++) {        

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    }

    // 修正1：添加int[][] arr参数，接收要打印的二维数组
    public static void printArray(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
             // 修正2：列遍历使用arr[i].length（正确的列数）
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    }  
}
