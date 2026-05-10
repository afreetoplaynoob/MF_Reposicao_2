import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            final double PI = Math.PI;
            
            while (sc.hasNext()) {
                double a = sc.nextDouble();
                if (a == 0) {
                    break;
                }
                
                double b = sc.nextDouble();
                double thetaDegrees = sc.nextDouble();
                double thetaRadians = thetaDegrees * (PI / 180.0);
                
                double area = 0.5 * a * b * Math.sin(thetaRadians);
                
                System.out.printf("%.4f\n", area);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}