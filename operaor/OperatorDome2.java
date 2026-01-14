package operaor;

public class OperatorDome2 {
    public static void main(String[] args){
        print2(10);
    }

    public static void print(int a){
        a++;
        ++a;
           //
        a--;
        --a;
        System.out.println(a);
    }
    public static void print2(int a){
        int b = a++;  //先给再加
        System.out.println(a +"\n"+ b); //11,10
        int c = ++a;  //先加再给
        System.out.println(a); //12
        System.out.println(c); //12
    }
}
