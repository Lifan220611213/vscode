package branch;
import java.util.Scanner;

public class SwitchDemo3 {
    public static void main(String[] args) {
        test1();
    }

    public static void test1(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您的性别：");
        String sex =  sc.next();    
        switch(sex){
            case"男":
            System.out.println("推荐书籍：<<老人与海>>");
            break;
            case"女":
            System.out.println("推荐书籍：<<呼啸山庄>>");
            break;
            default:
            System.out.println("性别无效，暂无推荐书籍。");
        }
        sc.close();
    }
}
