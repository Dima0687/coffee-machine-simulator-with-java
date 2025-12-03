package de.eisner;


import de.eisner.commands.*;

import java.util.*;

public class CoffeeMachine {
    private static final Scanner scanner = new Scanner(System.in);
    private static final int MAX_CUPS_BEFORE_CLEANING = 10;
    private final Ingredients ing = new Ingredients();
    private final DepositBox money = new DepositBox();
    private int cupSinceCleaning = 0;

    private final Map<String, ActionCommand> commands = new HashMap<>();

    public CoffeeMachine() {

        commands.put("buy", new BuyCommand(this, scanner));
        commands.put("fill", new FillCommand(this, scanner));
        commands.put("take", new TakeCommand(this));
        commands.put("remaining", new RemainingCommand(this));
        commands.put("clean", new CleanCommand(this));
    }

    public boolean needsCleaning() {
        return cupSinceCleaning >= MAX_CUPS_BEFORE_CLEANING;
    }

    public void markCoffeeMade() {
        cupSinceCleaning++;
    }

    public void clean() {
        cupSinceCleaning = 0;
    }

    public boolean canMake(Coffee c) {
        String message = "Sorry, not enough %s!%n%n";
        if (ing.water < c.water) {
            System.out.printf(message, "water");
            return false;
        }

        if (ing.milk < c.milk) {
            System.out.printf(message, "milk");
            return false;
        }

        if (ing.beans < c.beans) {
            System.out.printf(message, "coffee beans");
            return false;
        }

        if (ing.cups < 1) {
            System.out.printf(message, "cups");
            return false;
        }

        System.out.println("I have enough resources, making you a coffee!\n");
        return true;
    }

    public void printState() {
        System.out.printf("""
                
                The coffee machine has:
                %d ml of water
                %d ml of milk
                %d g of coffee beans
                %d disposable cups
                $%d of money
                
                """, ing.water, ing.milk, ing.beans, ing.cups, money.money);
    }

    public void executeAction(String action) {
        ActionCommand cmd = commands.get(action);
        if (cmd != null) cmd.execute();
    }

    public void makeCoffee(Coffee coffee) {
        ing.water -= coffee.water;
        ing.milk -= coffee.milk;
        ing.beans -= coffee.beans;
        ing.cups -= 1;
        money.money += coffee.cost;
    }

    public void fill(int w, int m, int b, int c) {
        ing.water += w;
        ing.milk += m;
        ing.beans += b;
        ing.cups += c;
    }

    public int takeMoney() {
        int taken = money.money;
        money.money = 0;
        return taken;
    }

    public static void main(String[] args) {
        CoffeeMachine cm = new CoffeeMachine();

        while (true) {
            System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
            String action = scanner.nextLine().trim();

            if ("exit".equalsIgnoreCase(action)) break;

            cm.executeAction(action);
        }
    }
}