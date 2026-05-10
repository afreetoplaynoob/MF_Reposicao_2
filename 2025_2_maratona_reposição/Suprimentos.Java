import java.util.Scanner;

public class Suprimentos {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                
                long saldoAtual = 0;
            long menorSaldo = 0;

            for (int i = 0; i < n; i++) {
                int t = sc.nextInt();
                saldoAtual += t;

                if (saldoAtual < menorSaldo) {
                    menorSaldo = saldoAtual;
                }
            }

            if (menorSaldo < 0) {
                System.out.println(Math.abs(menorSaldo));
            } else {
                System.out.println(0);
            }
        }

        sc.close();
        } catch (Exception e) {
                e.printStackTrace();
        }
    }
}