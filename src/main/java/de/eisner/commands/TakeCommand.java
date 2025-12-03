package de.eisner.commands;


import de.eisner.CoffeeMachine;

public class TakeCommand implements ActionCommand {

    private final CoffeeMachine machine;

    public TakeCommand(CoffeeMachine machine) {
        this.machine = machine;
    }

    @Override
    public void execute() {
        System.out.printf("I gave you $%d%n", machine.takeMoney());
    }
}
