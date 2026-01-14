package Array;
import java.util.Random;

public class ArrayTest4 {
    public static void main(String[] args) {
        start();
    }

    public static void start(){
        //1.做牌：创建一个动态初始化数组存储54张牌。
        String[] poker = new String[54];  
        //poker = {null,null,null,null,.....}
        //           0    1    2    3    4  .. .. . . . .
        //2.准备四种花色，还有点数，在开始做牌存入数组中
        String[] color = {"♦","♠","♥","♣"};
        String[] number = {"3","4","5","6","7","8","9","10","J","Q","K","A","2"};

        //3.遍历点数，再遍历花色
        int index = 0;  //定义一个变量记录牌存储的位置
        for(int i = 0;i < number.length;i ++){
            for(int j = 0;j < color.length;j ++){
                poker[index++] = color[j] + number[i];
            }
        }

        //4.将大小王存入数组中
        poker[index++] = "小王";
        poker[index] = "🤡";

        //5.打印牌
        System.out.println("新牌：");
        for(int i = 0;i < poker.length;i ++){
            System.out.println(poker[i]+"");
        }
        System.out.println("");//换行

        //6.洗牌：把54张牌的数组poker中的牌顺序打乱   
        for(int i = 0;i < poker.length;i ++){
            // 随机获取两个索引
            int index1 = (int)(Math.random() * poker.length);
            int index2 = (int)(Math.random() * poker.length);
            
            //每一次都需要让index1和index2这两个索引位置处的数据交换
            //1.定义一个临时变量，赋值给index1索引位置。
            String temp = poker[index1];
            poker[index1] = poker[index2];
            poker[index2] = temp;
        }

        System.out.println("洗牌后：");
        for(int i = 0;i < poker.length;i ++){
            System.out.println(poker[i]+"\t");
        }
    }
}
