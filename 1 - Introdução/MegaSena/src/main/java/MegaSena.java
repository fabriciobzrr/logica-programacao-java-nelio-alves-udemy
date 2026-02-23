import java.util.Random;

public class MegaSena {
    public static void main(String[] args) {
        Random rand = new Random();
//        int i = 0;
        /*while (i < 6) {
            int num = rand.nextInt(60);
            System.out.println(num);
            i++;
        }*/
        for(int i = 0; i < 6; i++) {
            int num = rand.nextInt(60);
            System.out.println(num);
        }
    }
}
