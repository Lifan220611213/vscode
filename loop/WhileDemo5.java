package loop;

public class WhileDemo5 {
    public static void main(String[] args){
        calc();
    }
    //复利计算，本金10万，利率1.7%，多少年后本金翻倍
    public static void calc(){
        double money = 100000;
        double rate = 0.017;
        //int year = 0;

        //控制循环
        int year = 0;
        while (money <= 200000){
            money += money * rate;
            year ++;
        }
        System.out.println("需要"+year+"年");
    }
}
