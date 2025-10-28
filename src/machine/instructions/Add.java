package machine.instructions;

import machine.Maquina;

public class Add implements Instruction {
    private Maquina machine;

    /**
     * Create a new instruction.
     * @param machine
     */
    public Add(Maquina machine)
    {
        this.machine = machine;
    }

    /**
     * Pops the second and then first operands off the stack, and
     * pushes the result of the first added by the second.
     */
    @Override
    public void execute()
    {
        int first = machine.getInstructionStack().pop(); //first pop
        int second = machine.getInstructionStack().pop(); //second pop
        int result = first + second;
        machine.getInstructionStack().push(result);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "ADD";
    }
}
