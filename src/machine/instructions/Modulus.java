package machine.instructions;

import machine.Maquina;

public class Modulus implements Instruction{
    private Maquina machine;

    /**
     * create a new instruction
     * @param machine
     */
    public Modulus(Maquina machine)
    {
        this.machine = machine;
    }

    /**
     *Pops the second and then first operands off the stack,
     * and pushes the result of the first modulus by the second.
     */
    @Override
    public void execute() {
        int second = machine.getInstructionStack().pop(); //first pop
        int first = machine.getInstructionStack().pop(); //second pop
        int result = first % second;
        machine.getInstructionStack().push(result);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "MOD";
    }
}
