package loop;

public class WhileTest6 {
    public static void main(String[] args){
        test1();
    }

    public static void test1(){
        int height = 88488600;
        int height1 = 1;
        int n = 0;
        while (height1 <= height){
            height1 = height1 * 2;
            n ++;
        }
        System.out.println("需要对折"+n+"次");
    }
}
