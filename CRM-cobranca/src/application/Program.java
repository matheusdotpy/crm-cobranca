package application;

import entities.Client;
import entities.Debt;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int idC = 1;

        System.out.print("Informe o nome do cliente: ");
        String name = sc.nextLine();
        System.out.print("Informe o cpf do cliente: ");
        String cpf = sc.nextLine();
        System.out.print("Cliente tem dados de contato (y/n)? ");
        char response = sc.nextLine().charAt(0);

        Client client;

        if (response == 'y') {
            System.out.print("Informe o numero do cliente: ");
            String phone = sc.nextLine();
            System.out.print("Informe o email do cliente: ");
            String email = sc.nextLine();

            client = new Client(idC, cpf, name, phone, email);
        } else {
            client = new Client(idC, cpf, name);
        }


        Debt debt;

        int idD = 1;

        System.out.print("Informe o valor principal do cliente: ");
        double amount = sc.nextDouble();
        System.out.print("Informe a data de vencimento do cliente: ");
        String dueDate = sc.next();
        System.out.print("Informe o STATUS do cliente: ");
        String status = sc.next();
        System.out.print("Informe a % atual de juros do cliente: ");
        double interestRate = sc.nextDouble() / 100;

        debt = new Debt(amount, dueDate, idD, interestRate, status);

        System.out.println(client);
        System.out.println(debt);

        sc.close();
    }

}
