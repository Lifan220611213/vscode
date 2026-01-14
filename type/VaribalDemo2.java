package type;
public class VaribalDemo2 {
    public static void main(String[] args) {
            printVariable();
        } 
        
        public static void printVariable(){
        //定义八种基本数据类型的变量
        byte b = 10;
        short s = 20;
        int i = 30;
        //随便写一个整数字面量默认是int类型，虽然没有超过long的范围但是超过了int的范围所以会报错
        //需要在后面加上L或l
       long l = 22222222222222L;

       //2.浮点型
       //随便写一个浮点数字面量默认是double类型，如果希望1.1是float类型，必须加上f或者F
       float f2 = 1.1f;
       double f = 2.2;

       //字符型
       char a = 'a';

       //布尔型
       boolean flag = true;
       boolean flag2 = false;

       //5.字符串型（引用数据类型） ； 定义字符串变量记住字符串数据的
       String str = "hello";
       System.out.println(str);
    
    }
}
