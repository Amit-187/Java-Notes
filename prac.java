import Amit.first;
import java.util.Random;

public class prac {
    public static void main(String[] args) {
        first obj = new first();
        obj.something();
        Random rand = new Random();
        int num;
        num = rand.nextInt(500);
        System.out.println(num);
    }
}
