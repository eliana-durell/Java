package interpreter.nodes.action;

import common.SymbolTable;
import interpreter.nodes.expression.ExpressionNode;

import java.io.PrintWriter;
/**
 * author: Eliana Durell
 */

public class Print implements ActionNode {
    private ExpressionNode child;
    public Print(ExpressionNode child)
    {
        this.child = child;
    }
    /**
     * Print the statement to standard output in the format "Print"
     * followed by the infix form of the expression.
     */
    @Override
    public void emit() {
        System.out.print("Print ");
        child.emit();
    }

    /**
     * Generates the MAQ instructions that when instructed will perform the print action.
     * @param out the stream to write output to using out.println()
     */
    @Override
    public void compile(PrintWriter out) {
        child.compile(out);
        out.println("PRINT");
    }

    /**
     *Evaluate the child expression and print the result to standard output.
     * @param symTbl the table where variable values are stored
     */
    @Override
    public void execute(SymbolTable symTbl) {
        System.out.println( child.evaluate(symTbl) );
    }
}
