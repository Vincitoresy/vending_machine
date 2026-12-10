package model;

import java.util.Scanner;

public class CardAcceptor implements PaymentAcceptor {
    private int amount;
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public void replenishBalance() {
        System.out.print("Введите номер банковской карты: ");
        String cardNumber = scanner.nextLine();

        System.out.print("Введите одноразовый пароль: ");
        String password = scanner.nextLine();

        System.out.print("Введите сумму пополнения: ");
        int replenishment = Integer.parseInt(scanner.nextLine());

        amount += replenishment;

        System.out.println("Оплата подтверждена. Баланс пополнен на " + replenishment);
    }
}