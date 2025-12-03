package de.eisner.commands;


import de.eisner.CoffeeMachine;

public class RemainingCommand implements ActionCommand {

    private final CoffeeMachine machine;

    public RemainingCommand(CoffeeMachine machine) {
        this.machine = machine;
    }

    @Override
    public void execute() {
        machine.printState();
    }
}
