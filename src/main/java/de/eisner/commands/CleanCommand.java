package de.eisner.commands;


import de.eisner.CoffeeMachine;

public class CleanCommand implements ActionCommand {

    private final CoffeeMachine machine;

    public CleanCommand(CoffeeMachine machine) {
        this.machine = machine;
    }

    @Override
    public void execute() {
        machine.clean();
        System.out.println("I have been cleaned!");
    }
}
