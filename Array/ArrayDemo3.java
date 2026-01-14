package Array;

public class ArrayDemo3 {
    public static void main(String[] args) {
        //数组求最值
        int[] scores = {15,9000,10000,20000,9500,-5};
        int max = getMax(scores);
        System.out.println("最大值是："+max);
    }

    //找最值
    public static int getMax(int[] arr){
        int max = arr[0];
        for(int i = 1;i < arr.length;i ++){
            int data = arr[i];  //效率高，如果用数组名每次都要去找数组。
            if(data > max){
                max = data;
            }
        }
        return max;
    }
}
