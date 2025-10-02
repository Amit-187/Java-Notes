package Calc.folder.folder1.folder2;

class calculator{
    void calculate(int a, int b){
        System.out.println("This is the calculator" + a+b);
    }
}

class ScCalculator{
    void calculate(int a, int b){
        System.out.println("This is the calculator" + Math.sin(a+b));
    }
}
class HyCalculator{
    void calculate(int a, int b){
        System.out.println("This is the calculator" + a+b);
        System.out.println("This is the calculator" + Math.sin(a+b));
    }
}



public class problem1{
    public static void main(String[] args) {
        System.out.println("This is the main method");
    }
}