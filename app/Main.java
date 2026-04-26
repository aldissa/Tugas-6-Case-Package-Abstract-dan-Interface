package app;

import java.util.Scanner;
import model.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Pilih Laptop: ");
        System.out.println("1. Lenovo");
        System.out.println("2. Toshiba");
        System.out.println("3. MacBook");
        System.out.print("Pilihan: ");
        int pilih = input.nextInt();
        input.nextLine();

        Laptop laptop;

        if (pilih == 1) {
            laptop = new Lenovo();
        } else if (pilih == 2) {
            laptop = new Toshiba();
        } else {
            laptop = new MacBook();
        }

        LaptopUser user = new LaptopUser(laptop);

        String command;

        do {
            System.out.println("\nMasukkan perintah (ON/OFF/UP/DOWN/EXIT): ");
            command = input.nextLine();

            switch (command.toUpperCase()) {
                case "ON":
                    user.turnOnLaptop();
                    break;
                case "OFF":
                    user.turnOffLaptop();
                    break;
                case "UP":
                    user.makeLaptopLouder();
                    break;
                case "DOWN":
                    user.makeLaptopSilence();
                    break;
                case "EXIT":
                    System.out.println("Program selesai");
                    break;
                default:
                    System.out.println("Perintah tidak dikenal!");
            }
        } while (!command.equalsIgnoreCase("EXIT"));

        input.close();
    }
}