package type;

public class Typedemo2{
    public static void main(String[] args) {
    //目标；理解表达式的自动类型提升
    calc(4,2,1.1,'A');
    }

    //需求；接收各种类型的数据运算
    public static double calc(int a,int b,double c,char r){
        //System.out.println(a + b + c + r) ;
        double result = a + b + c + r;
        System.out.println(result);
        double ro = 3.14;
        return ro;
    }

    public static int calc2(byte a,byte b) {
        return a + b;
    }

    public static byte calc3(byte a,byte b) {
        byte c =(byte) (a + b);
        return c;
    }
}

