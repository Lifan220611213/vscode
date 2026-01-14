package operaor;

public class OperatorDome6 {
    //目标：掌握逻辑运算符的使用
    public static void main(String[] args){
        /*System.out.println(isMatch(180,77,'女'));
        System.out.println(isMatch2(179,200));
        isMatch3(true);
        System.out.println("=============================");
        isMath4();
        System.out.println("=============================");*/
        print();
    }
    
    //需求：判断某人是否符合要求，符合返回true，否则返回false
    //条件：身高高于170，体重60-80之间，性别为女
    // & 必须前后条件都是true结果才是true，只要有一个是false，结果就是false
    public static boolean isMatch(int height,int weight,char sex){
        Boolean result = height > 170 & weight >=60 &weight <= 80 & sex == '女';
        return result;
    }
    // 逻辑或，只要前后条件有一个为true，结果就为true，一个为法拉瑟，结果为false
    public static boolean isMatch2(int height,int income){
        boolean result = height >= 180 | income > 200000;
        return result;
    }

    //非，你真我假，你假我真
    public static boolean isMatch3(boolean flag){
        System.out.println(!flag);
        return flag;
    }
    // ^异或，相同条件为false，否则为true      
    public static void isMath4(){
        System.out.println(false^false);
        System.out.println(true^true);
        System.out.println(false^true);
        System.out.println(true^false);
    }

    // 判断 && || 与 & | 的区别
    public static void print(){
        int a = 111;
        int b = 6;
        //System.out.println(a > 1000 && ++b >1); //false && 前面为false后面不跑
        System.out.println(a > 1000 & ++b >1);  //false & 左边为false右边依旧执行
        System.out.println(b);

        int i = 10;
        int j = 20;
        System.out.println(i > 6 | ++j > 1);
        System.out.println(j);
    } 
}
