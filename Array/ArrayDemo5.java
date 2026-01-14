package Array;

public class ArrayDemo5 {
    public static void main(String[] args) {
        printArray2();
    }

    
    /*public static void printArray(){
        String[][] classroom ={
            {"永恩", "腕豪", "崔丝塔娜"},    
            {"凯特琳", "墨菲特", "乐芙兰"},    
            {"亚托克斯", "凯隐", "亚索", "劫"},  
            {"露露", "古加拉斯"} 
        };
    
        // 访问:数组名[行索引]
        String[] names = classroom[2];
        for(int i = 0 ;i < names.length;i ++){
            System.out.println(names[i]);
        } 
        
        //访问2：数组名[行索引][列索引]
        System.out.println(classroom[1][1]);
        System.out.println(classroom[3].length); //长度
        
        //动态初始化数组
        int[][] arr = new int[3][5]; //3行5列
    }*/
    
    public static void printArray2(){
         String[][] classroom ={
            {"永恩", "腕豪", "崔丝塔娜"},    
            {"凯特琳", "墨菲特", "乐芙兰"},    
            {"亚托克斯", "凯隐", "亚索", "劫"},  
            {"露露", "古加拉斯"} 
        };

        for (int i = 0; i < classroom.length; i++) {
            // i = 0 1 2 3 
            /*表示一、核心含义：赋值的是 “数组引用”，classroom[i]是一个一维数组。
             将这个一维数组的 ** 引用（内存地址）** 赋值给变量 names；
             赋值后，names 和 classroom[i] 指向同一个一维数组
            （修改 names 中的元素，classroom[i] 中的元素也会同步变化，因为它们是同一个数组的引用）*/
            String[] names = classroom[i]; 
            // 这个表示访问每个一维数组
            for (int j = 0; j < names.length; j++) {
              }
            System.out.println();
        }
        
        System.out.println("============另一种遍历方式=============");
        for (int i = 0; i < classroom.length; i++) {
            for (int j = 0; j < classroom[i].length; j++) {
                System.out.print(classroom[i][j]);
            }
            System.out.println();
        }

        randomizeArray2(classroom);
    }

    public static void randomizeArray2(String[][] classroom){
        for (int i = 0; i < classroom.length; i++) {
            for (int j = 0; j < classroom[i].length; j++) {    
                int indexi = (int)(Math.random() * classroom.length);
                int indexj = (int)(Math.random() * classroom[indexi].length);
                String temp = classroom[i][j];
                classroom[i][j] = classroom[indexi][indexj];
                classroom[indexi][indexj] = temp;
            }
        }

        System.out.println("随机输出：");

        for (int i = 0; i < classroom.length; i++) {        

            for (int j = 0; j < classroom[i].length; j++) {
                System.out.print(classroom[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
