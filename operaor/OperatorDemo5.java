package operaor;

public class OperatorDemo5 {
    public static void main(String[] args){
        print (10,40);
        print2(99);
        System.out.println(getMax(10,20,50));
    }

    public static void print(int a,int b){
        int max = a > b ? a:b;
        System.out.println(max);
        
    }

    public static void print2(int score){
        String result = score > 60 ? "合格":"不合格";
        System.out.println(result);
    }

    public static int getMax(int a,int b,int c){
        int max = a > b ? a : b;  //a > b,将a赋给max,否则将b赋给max
        max = max > c ? max : c;
        return max;
    }

    public static int getMax2(int a,int b, int c){
        //三元运算符的嵌套
        int max = a > b ? (a > c ? a : c) :(b > c ? b : c);
        return max; 
    }
}
