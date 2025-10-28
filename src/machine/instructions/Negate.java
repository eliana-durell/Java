package machine.instructions;

import machine.Maquina;

public class Negate implements Instruction{
    private Maquina machine;

    /**
     * Create a new instruction.
     * @param machine
     */
    public Negate(Maquina machine)
    {
        this.machine = machine;
    }

    /**
     *Pops the operand off the stack, and pushes the result of negating it.
     */
    @Override
    public void execute()
    {
        int first = machine.getInstructionStack().pop(); //first pop
        int result = -1 * first;
        machine.getInstructionStack().push(result);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "NEG";
    }
}
