package loop;

public class ForForDemo8 {
    public static void main(String[] args){
        //目标：搞清嵌套循环的流程
        //test();
        test1();
    }

    public static void test(){
        //需求:打印四行五列的星星
        //1.定义一个循环控制打印几行
        for(int i = 1;i <= 4;i ++){
            for(int j = 1;j <= 5;j ++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    //初始化会让到9后变为1。
    public static void test1(){
        for(int i = 1;i <= 9;i ++){
            int j = 1;
            while((j <= i) && (j <= 9)){
                System.out.print(i+"×"+j+"="+i*j + "\t");
                j ++;
            }
            System.out.println("");
        }
    }
}
