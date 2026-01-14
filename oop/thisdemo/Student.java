package oop.thisdemo;

public class Student {
    String name;
    public void print(){
        //this是一个变量。用在这个方法里面，用于拿到当前的对象
        //那个对象调用这个方法，this就拿到那个对象
        System.out.println(this.name);
    }

    public void printHobby(String name){
        System.out.println(this.name + "喜欢" +name);
    }
}