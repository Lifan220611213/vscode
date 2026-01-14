package branch;

public class SwitchDemo4 {
    public static void main(String[] args){
    //搞清Swtich的注意事项，穿透性的应用
        test3();
    }
    //1.表达式类型只能是byte、short、int、char，jdk5开始支持枚举，JDK7开始支持String，不支持double、float、long

//    public static void test1(){
//        double  a = 10.5;
//        switch (a){
//           case
//        }
    
    //2.case给出的值需不允许重复，且只能是字面量，不能是变量。
/*    public static void test2(){
        int a = 10;
        int b = 15;
        switch(a){
            case 10:
                System.out.println("10");
                break;
            case b:
                System.out.println("15")
                break;
            default:
                System.out.println("default");
}*/
//3.写switch的时候不要忘了break，否则会出现穿脱现象。
//穿透性的作用：通过程序的case块，可以通过穿透性进行合并，减少重复代码的书写。
    public static void test3(){
        //没有break就会一直往下运行。
        String week = "周二";
        switch(week) {
            case "周一":
                System.out.println("努力学习");
                break;
            case "周二":
                System.out.println("打游戏");
                break;
            case "周三":
                System.out.println("打游戏");
                break;
            case "周四":
                System.out.println("打游戏");
                break;
            case "周五":
                System.out.println("整理代码");
                break;
            case "周六":
                System.out.println("整理代码");
                break;
            case "周日":
                System.out.println("豆包");
            default:
                System.out.println("日期有误");                

        }
    }
}
