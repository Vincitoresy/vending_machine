import model.CardAcceptor;
import model.CoinAcceptor;
import model.PaymentAcceptor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PaymentAcceptor paymentAcceptor;

        while (true) {
            System.out.println("Выберите способ оплаты:");
            System.out.println("1 - Монеты");
            System.out.println("2 - Банковская карта");

            String choice = scanner.nextLine();

            if ("1".equals(choice)) {
                paymentAcceptor = new CoinAcceptor(0);
                break;
            }

            if ("2".equals(choice)) {
                paymentAcceptor = new CardAcceptor();
                break;
            }

            System.out.println("Ошибка: выберите 1 или 2");
        }

        AppRunner.run(paymentAcceptor);
    }
}