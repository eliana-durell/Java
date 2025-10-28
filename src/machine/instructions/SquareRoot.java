package machine.instructions;
import common.Errors;
import machine.Maquina;

import java.lang.Math;

public class SquareRoot implements Instruction{
    private Maquina machine;

    /**
     * Create a new instruction.
     * @param machine
     */
    public SquareRoot(Maquina machine)
    {
        this.machine = machine;
    }

    /**
     *Pops the operand off the stack, and pushes the integer result of taking the square root of it.
     */
    @Override
    public void execute()
    {
        int first = machine.getInstructionStack().pop();
        if(first < 0)
        {
            Errors.report(Errors.Type.NEGATIVE_SQUARE_ROOT);
        }
        int result = (int) Math.sqrt(first) ;
        machine.getInstructionStack().push(result);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "SQRT";
    }
}
