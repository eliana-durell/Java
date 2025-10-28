package machine.instructions;

import common.SymbolTable;
import machine.Maquina;

public class Store implements Instruction{
    /** the name of the variable */
    private String name;
    private Maquina machine;

    /**
     *
     * @param name
     * @param machine
     */
    public Store(String name, Maquina machine)
    {
        this.name = name;
        this.machine = machine;
    }

    /**
     *Pops the value off the top of stack and sets the variable's
     * value in the symbol table to the value.
     */
    @Override
    public void execute()
    {
        int first = machine.getInstructionStack().pop();
        machine.getSymbolTable().set(name, first);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "STORE " + name;
    }
}
