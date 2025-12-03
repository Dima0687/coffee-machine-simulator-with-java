package de.eisner.commands;


import de.eisner.CoffeeMachine;

import java.util.Scanner;

public class FillCommand implements ActionCommand {

    private final CoffeeMachine machine;
    private final Scanner scanner;

    public FillCommand(CoffeeMachine machine, Scanner scanner) {
        this.machine = machine;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        String message = "Write how many %s you want to add:%n";
        try {
            System.out.printf(message, "ml of water");
            int w = Integer.parseInt(scanner.nextLine());

            System.out.printf(message, "ml of milk");
            int m = Integer.parseInt(scanner.nextLine());

            System.out.printf(message, "grams of coffee beans");
            int b = Integer.parseInt(scanner.nextLine());

            System.out.printf(message, "disposable cups");
            int c = Integer.parseInt(scanner.nextLine());

            machine.fill(w, m, b, c);
        } catch (NumberFormatException nfe) {
            System.out.println("Wrong number format, it has to be numeric!");
        }
    }
}
