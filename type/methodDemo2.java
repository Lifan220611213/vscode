package type;
public class methodDemo2 {
    public static void main(String[] args){
        //目标认识方法重载
    }
        //定义一个方法
    public static void print(int a){
        System.out.println(a);
    }

        //定义一个重载方法

    public static void print(String str){
        System.out.println(str);
    }
        
    public static void print(double d,int a){
        System.out.println(d);
    }

    /*public static void print(double d1,int a2){
        System.out.println();
    }*/
    //重复的方法，冲突
        //注意；方法重载只关心名称相同，形参列表不同（类型不同，个数不同,顺序不同），其他无所谓
}
