package loop;

public class DoWhileDemo {
    public static void main(String[]args){
        test1();
    }

    public static void test1(){
        int i = 0;
        do{
            System.out.println("HelloWorld!");
            i ++;
        } while(i < 3);
    }
}
