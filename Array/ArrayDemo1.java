package Array;

public class ArrayDemo1 {
    public static void main(String[] args) {
        //目标：认识使用数组的好处，数组的定义，访问
        randomCall();
    }

    public static void randomCall(){
        //定义一个数组，存储5个学生的名字
        //静态初始化数组：定义数组的时候，数据已经确定好了
        //String[] {"张三","李赛","阳涛","何佳怡","刘京涛","呆头"};
        String[] names = new String[]{"张三","李赛","阳涛","何佳怡","刘京涛","呆头"};
        //索引默认从零开始，              0      1      2      3       4       5
        
        //2。随机获得一个索引值
        //Math.random() : [0-1) 之间的小数
        //name.length: 元素个数： 5
        int index = (int)(Math.random()*names.length); //[0 - 5) - [0 - 4]

        //3.根据索引值，获取数组中的元素  :  数组名[索引值]
        String name = names[index];
        System.out.println(name);
    }
}

