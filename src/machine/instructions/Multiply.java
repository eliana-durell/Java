package machine.instructions;

import machine.Maquina;

public class Multiply implements Instruction{
    private Maquina machine;

    /**
     * create a new instruction
     * @param machine
     */
    public Multiply(Maquina machine)
    {
        this.machine = machine;
    }

    /**
     *Pops the second and then first operands off the stack,
     *  and pushes the result of the first multiplied by the second.
     */
    @Override
    public void execute()
    {
        int first = machine.getInstructionStack().pop(); //first pop
        int second = machine.getInstructionStack().pop(); //second pop
        int result = first * second;
        machine.getInstructionStack().push(result);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "MUL";
    }
}
