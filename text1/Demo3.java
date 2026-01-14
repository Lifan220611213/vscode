package text1;

public class Demo3 {
    public static void main(String[] args){
        //在无返回值的的方法中单独使用return，提前结束方法 一天打个几百个字
        div(10,0);  
    }

    public static void div(int a,int b){
        if(b == 0){
            System.out.println("除数不能为0");
            return;  //提前结束方法。 卫语言风格
        }
        System.out.println(a/b);
    }
}
