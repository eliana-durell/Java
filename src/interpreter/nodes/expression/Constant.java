package interpreter.nodes.expression;

import common.SymbolTable;

import java.io.PrintWriter;

/**
 * author: Eliana Durell
 */

public class Constant implements ExpressionNode{
    /**  the value */
    private int value;

    /**
     * Create a new constant.
     * @param value
     */
    public Constant(int value)
    {
        this.value = value;
    }
    /**
     *Print the stored value to standard output.
     */
    @Override
    public void emit() {
        System.out.print(value);
    }
    /**
     *Generates the MAQ instruction for pushing the value.
     * @param out the stream to write output to using out.println()
     */
    @Override
    public void compile(PrintWriter out) {
        out.println("PUSH " + value);
    }
    /**
     * @param symTbl the symbol table, if needed, to fetch the variable values.
     * @return Return the stored value when evaluated.
     */
    @Override
    public int evaluate(SymbolTable symTbl) {
        return value;
    }
}
