package oop.object;

public class classmatetest {
    public static void main(String[] args) {
        classmate z1 = new classmate();
        z1.name = "播妞";
        z1.chineseGrade = 100;
        z1.mathGrade = 100;
        z1.printAllScore();
        z1.printAverageScore();

        classmate z2 = new classmate();
        z2.name = "播仔";
        z2.chineseGrade = 59;
        z2.mathGrade = 100;
        z2.printAllScore();
        z2.printAverageScore();
    }
}

