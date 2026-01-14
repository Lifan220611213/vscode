package type;
//1.导包；告诉我们自己的程序，去JDK哪里找Scaner程序包
import java.util.Scanner;
public class ScannerDemo1 {
    public static void main(String[] args){
        printuSerInfo();
    }

    public static void printuSerInfo(){
        //2.创建对象，（抄写这一行代码，得到一个Scanner扫描对象）
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名：");
        //调取sc的功能next，让程序在这一行暂停，等用户输入一个字符串名称，直到按回车，把名字交给变量username再往下走
        String username = sc.next();
        System.out.println("名字是：" + username);

        System.out.println("请输入年龄：");
         //让程序在这一行暂停，等到用户输入一个整数，按回车后，把年龄交给age再往下走
        int age = sc.nextInt();
        System.out.println("欢迎：" + username);
        System.out.println("年龄：" + age);
    }
    
}
