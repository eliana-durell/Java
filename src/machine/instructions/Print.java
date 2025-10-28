package machine.instructions;

import machine.Maquina;

public class Print implements Instruction{
    private Maquina machine;

    /**
     * Create a new instruction.
     * @param machine
     */
    public Print(Maquina machine)
    {
        this.machine = machine;
    }

    /**
     *Pops the top operand off the stack and prints the resulting value.
     */
    @Override
    public void execute()
    {
        int first = machine.getInstructionStack().pop(); //first pop
        System.out.println(first);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "PRINT";
    }
}
