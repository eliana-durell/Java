package machine.instructions;

import common.Errors;
import machine.Maquina;

public class Divide implements Instruction {
    private Maquina machine;

    /**
     *Create a new instruction.
     * @param machine
     */
    public Divide(Maquina machine)
    {
        this.machine = machine;
    }
    /**
     *Pops the second and then first operands off the stack,
     * and pushes the result of the first divided by the second.
     * catches error of dividing by 0
     */
    @Override
    public void execute() {
        int second = machine.getInstructionStack().pop(); //first pop
        int first = machine.getInstructionStack().pop(); //second pop
        if(second == 0)
        {
            Errors.report(Errors.Type.DIVIDE_BY_ZERO);
        }
        int result = first / second;
        machine.getInstructionStack().push(result);
    }

    /**
     * @return a short string describing what this instruction will do
     */
    @Override
    public String toString()
    {
        return "DIV";
    }
}
