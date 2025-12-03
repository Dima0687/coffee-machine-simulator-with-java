package de.eisner.commands;


import de.eisner.Coffee;
import de.eisner.CoffeeMachine;

import java.util.Scanner;

public class BuyCommand implements ActionCommand {

    private final CoffeeMachine machine;
    private final Scanner scanner;

    public BuyCommand(CoffeeMachine machine, Scanner scanner) {
        this.machine = machine;
        this.scanner = scanner;
    }

    @Override
    public void execute() {

        if (machine.needsCleaning()) {
            System.out.println("I need cleaning!");
            return;
        }

        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
        String choice = scanner.nextLine().trim();

        if ("back".equalsIgnoreCase(choice)) return;

        Coffee coffee = switch (choice) {
            case "1" -> Coffee.ESPRESSO;
            case "2" -> Coffee.LATTE;
            case "3" -> Coffee.CAPPUCCINO;
            default -> null;
        };

        if (coffee == null) return;

        if (!machine.canMake(coffee)) return;

        machine.makeCoffee(coffee);
        machine.markCoffeeMade();
    }
}
