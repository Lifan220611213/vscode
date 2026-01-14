package loop;

public class BreakAndContinueDeMo {
    //break,continue的作用
    public static void main(String[] args){
        test2();
    }

    public static void test1(){
        for(int i = 0;i <= 10;i ++){
            if(i == 5){
                break;//跳出并结束循环
            }
            System.out.println(i);
        }
    }

    public static void test2(){
        for(int i = 0;i <= 10;i ++){
            if(i == 5){
                continue;//跳出本次循环，继续下一次
            }
            System.out.println(i);
        }
    } 
}
