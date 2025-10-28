package interpreter.nodes.expression;

import common.Errors;
import common.SymbolTable;
import machine.Maquina;

import java.io.PrintWriter;
import java.util.List;


/**
 * author: Eliana Durell
 */

public class UnaryOperation implements ExpressionNode{
    /** ARB negation operator */
    public static final String NEG = "!";
    /** ARB square root operator */
    public static final String SQRT = "$";
    /** the legal unary operators, for use when parsing */
    public static final List< String > OPERATIONS =
            List.of(
                    NEG,
                    SQRT
            );
    private String operator;
    private ExpressionNode child;
    /**
     * Create a new UnaryOperation node.
     * @param operator
     * @param child
     */
    public UnaryOperation(String operator, ExpressionNode child)
    {
        this.operator = operator;
        this.child = child;
    }
    /**
     *Print to standard output the infix display of the child nodes
     *  preceded by the operator and without an intervening blank.
     */
    @Override
    public void emit() {
        System.out.print(operator);
        child.emit();
    }

    /**
     *Generates the MAQ instructions for this operation.
     * @param out the stream to write output to using out.println()
     */
    @Override
    public void compile(PrintWriter out) {

        if(operator.equals(NEG))
        {
            child.compile(out);
            out.println(Maquina.NEGATE);
        }
        else if(operator.equals(SQRT))
        {
            child.compile(out);
            out.println(Maquina.SQUARE_ROOT);
        }
    }

    /**
     *Compute the result of evaluating the child expression and applying the operator to it.
     * @param symTbl the symbol table, if needed, to fetch the variable values.
     * @return returns the modified value
     */
    @Override
    public int evaluate(SymbolTable symTbl) {
        int result = 0;
        if(operator.equals(NEG))
        {
            result = -1 * child.evaluate(symTbl);
        }
        else if(operator.equals(SQRT))
        {
            if(child.evaluate(symTbl) < 0)
            {
                Errors.report(Errors.Type.NEGATIVE_SQUARE_ROOT);
            }
            result = (int) Math.sqrt( child.evaluate(symTbl) );
        }
        return result;
    }
}
