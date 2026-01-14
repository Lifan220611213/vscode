package operaor;

public class OperatorDome3 {
    public static void main(String[] args){
        receive(5);
    }

    public static void receive(int b){
        int a  = 100;
        a += b;  //a = a+b;
        System.out.println(a);

        byte a1 = 10;
        byte a2 = 20;
        a1 += a2; //等价于a1 = (byte)(a1 + a2),扩展赋值运算符隐含了强制转换类型
        System.out.println(a1);
    }
}
