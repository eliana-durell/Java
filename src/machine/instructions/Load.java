package machine.instructions;

import common.Errors;
import common.SymbolTable;
import machine.InstructionStack;
import machine.Maquina;

public class Load implements Instruction{
    /** the value to push */
    private String name;
    private Maquina machine;

    /**
     *Create a new instruction.
     * @param name
     * @param machine
     */
    public Load(String name, Maquina machine)
    {
        this.name = name;
        this.machine = machine;
    }

    /**
     *Load the variables value from the symbol table and push it onto the stack.
     */
    @Override
    public void execute()
    {
        if(!machine.getSymbolTable().has(name))
        {
            Errors.report(Errors.Type.UNINITIALIZED, name);
        }
        int value = machine.getSymbolTable().get(name);
        machine.getInstructionStack().push(value);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "LOAD " + name;
    }
}
