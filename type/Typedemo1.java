package type;

public class Typedemo1 {
    public static void main(String[] args){
        //目标；认识自动类型转换，强制类型转换
        byte a = 12;
        print(a);
        print2(a);

        System.out.println("==========================");

        int i = 20;
        //print3 (i);  //类型范围大的变量不能直接赋值给类型范围小的变量

        //强制类型转换 类型 变量2= （类型） 变量1
        byte j = (byte) i;//强制类型转换
        print3(j);
        double k = 3.14;
        int l = (int) k;
        System.out.println(l);
    }

    public static void print(int b){
        System.out.println(b);
    }

     public static void print2(double c){
        System.out.println(c);
    }

    public static void print3(byte j){
        System.out.println(j);
    }
}
