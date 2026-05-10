import java.util.Scanner;

public class BaseInimiga {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int ds = sc.nextInt();
                int ys = sc.nextInt();
                
                int dm = sc.nextInt();
                int ym = sc.nextInt();
                
                for (int t = 1; t <= 5000; t++) {
                    if ((t + ds) % ys == 0 && (t + dm) % ym == 0) {
                        System.out.println(t);
                        break; // Encontrou o menor tempo, encerra a busca
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}