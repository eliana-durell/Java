package interpreter.nodes.expression;

import common.Errors;
import common.SymbolTable;

import java.io.PrintWriter;
import java.util.List;

/**
 * author: Eliana Durell
 */

public class BinaryOperation implements ExpressionNode{
    /** ARB addition operator */
    public final static String ADD = "+";
    /** ARB division operator */
    public final static String DIV = "/";
    /** ARB modulus operator */
    public final static String MOD = "%";
    /** ARB multiply operator */
    public final static String MUL = "*";
    /** ARB subtraction operator */
    public final static String SUB = "-";
    /** the legal binary operators, for use when parsing */
    public static final List< String > OPERATIONS =
            List.of(
                    ADD,
                    DIV,
                    MOD,
                    MUL,
                    SUB
            );
    /** the operator */
    private String operator;
    /** the left child expression */
    private ExpressionNode leftChild;
    /** the right child expression */
    private ExpressionNode rightChild;
    /**
     * Create a new BinaryOperation node.
     * @param operator
     * @param leftChild
     * @param rightChild
     */
    public BinaryOperation(String operator, ExpressionNode leftChild, ExpressionNode rightChild)
    {
        this.operator = operator;
        this.leftChild = leftChild;
        this.rightChild = rightChild;
    }

    /**
     *Print to standard output the infix display of the two child nodes
     * separated by the operator and surrounded by parentheses.
     */
    @Override
    public void emit() {
        System.out.print("( ");
        leftChild.emit();
        System.out.print(" " + operator + " ");
        rightChild.emit();
        System.out.print(" )");
    }

    /**
     *Generates the MAQ instructions for this operation.
     * @param out the stream to write output to using out.println()
     */
    @Override
    public void compile(PrintWriter out) {
        leftChild.compile(out);
        rightChild.compile(out);
        if(operator.equals(ADD))
        {
            out.println("ADD");
        }
        if(operator.equals(SUB))
        {
            out.println("SUB");
        }
        if(operator.equals(MUL))
        {
            out.println("MUL");
        }
        if(operator.equals(DIV))
        {
            out.println("DIV");
        }
        if(operator.equals(MOD))
        {
            out.println("MOD");
        }
    }

    /**
     *Compute the result of evaluating the child expression and applying the operator to it.
     * @param symTbl the symbol table, if needed, to fetch the variable values.
     * @return returns evaluated value
     */
    @Override
    public int evaluate(SymbolTable symTbl) {
        int result = 0;
        if(operator.equals(ADD))
        {
            result = leftChild.evaluate(symTbl) + rightChild.evaluate(symTbl);
        }
        else if(operator.equals(SUB))
        {
            result = leftChild.evaluate(symTbl) - rightChild.evaluate(symTbl);
        }
        else if(operator.equals(DIV))
        {
            if(rightChild.evaluate(symTbl) == 0)
            {
                Errors.report(Errors.Type.DIVIDE_BY_ZERO);
            }
            result = leftChild.evaluate(symTbl) / rightChild.evaluate(symTbl);
        }
        else if(operator.equals(MUL))
        {
            result = leftChild.evaluate(symTbl) * rightChild.evaluate(symTbl);
        }
        else if(operator.equals(MOD))
        {
            if(rightChild.evaluate(symTbl) == 0)
            {
                Errors.report(Errors.Type.DIVIDE_BY_ZERO);
            }
            result = leftChild.evaluate(symTbl) % rightChild.evaluate(symTbl);
        }
        return result;
    }
}

