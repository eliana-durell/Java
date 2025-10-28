package interpreter;

import common.Errors;
import common.SymbolTable;
import interpreter.nodes.ArbolesNode;
import interpreter.nodes.action.ActionNode;
import interpreter.nodes.action.Assignment;
import interpreter.nodes.action.Print;
import interpreter.nodes.expression.*;
import machine.Maquina;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

/**
 * The main program for the high level ARB language.  It takes a program in ARB,
 * converts it into a token list, builds the parse trees for each statement,
 * displays the program in infix, interprets/evaluates the program, then
 * compiles into MAQ instructions so that the machine, Maquina, can execute it.
 *
 * @author RIT CS, Eliana Durell
 */
public class Arboles {
    /** the terminating character when reading machine instructions from user (not file) */
    private final static String EOF = ".";

    /** the ARB print token */
    private final static String PRINT = "@";
    /** the ARB assignment token */
    private final static String ASSIGN = "=";

    /** the location to generate the compiled ARB program of MAQ instructions */
    private final static String TMP_MAQ_FILE = "tmp/TEMP.maq";
    private ArrayList<String> tokenList;
    private ArrayList<ActionNode> nodeList;

    /**
     * Create a new Arbelos instance.  The result of this method is the tokenization
     * of the entire ARB input into a list of strings.
     *
     * @param in where to read the ARB input from
     * @param stdin if true, the user should be prompted to enter ARB statements until
     *              a terminating ".".
     */
    public Arboles(Scanner in, boolean stdin) {
        tokenList = new ArrayList<>();
        nodeList = new ArrayList<>();
        if (stdin) {
            System.out.print("🌳 ");
        }
        String[] fields;
        System.out.println("(ARB) prefix...");
        while(in.hasNextLine())
        {
            fields = in.nextLine().strip().split("\\s+");
            Arrays.stream(fields).forEach((field) -> System.out.print(field + " ")); //lambda :o
            System.out.println();
            tokenList.addAll(Arrays.asList(fields));
        }
    }
    /**
     * Build the parse trees into the program which is a list of ActionNode's -
     * one per line of ARB input.
     */
    public void buildProgram() {
        while(tokenList.size() > 0) {
            String token = tokenList.remove(0);
            if(!token.equals(ASSIGN) && !token.equals(PRINT))
            {
                Errors.report(Errors.Type.ILLEGAL_ACTION, token);
            }
            else if(token.equals(ASSIGN))
            {
                String varName = tokenList.remove((0));
                Assignment assignNode = new Assignment(varName, parseToNode());
                nodeList.add(assignNode);
            }
            else if(token.equals(PRINT))
            {
                Print printNode = new Print(parseToNode());
                nodeList.add(printNode);
            }
        }
    }

    /**
     * parses token to a expressionNode
     * @return expressionNode
     */
    private ExpressionNode parseToNode() {
        if(tokenList.size() == 0)
        {
            Errors.report(Errors.Type.PREMATURE_END);
        }
        String expression = tokenList.remove(0);
        if(BinaryOperation.OPERATIONS.contains(expression))
        {
            ExpressionNode expressionNode = new BinaryOperation(expression, parseToNode(), parseToNode());
            return expressionNode;
        }
        else if(UnaryOperation.OPERATIONS.contains(expression))
        {
            ExpressionNode expressionNode = new UnaryOperation(expression, parseToNode());
            return expressionNode;
        }
        else if(expression.matches("^[a-zA-Z].*"))
        {
            ExpressionNode expressionNode = new Variable(expression);
            return expressionNode;
        }
        else if(expression.matches("\\-?\\d+"))
        {
            ExpressionNode expressionNode = new Constant(Integer.parseInt(expression));
            return expressionNode;
        }
        else
        {
            Errors.report(Errors.Type.ILLEGAL_OPERATOR, expression);
            ExpressionNode expressionNode = null;
            return expressionNode;
        }
    }
    /**
     * Displays the entire ARB program of ActionNode's to standard
     * output using emit().
     */
    public void displayProgram() {
        System.out.println("(ARB) infix...");
        for(ActionNode actionNode: nodeList)
        {
            actionNode.emit();
            System.out.println();
        }
    }
    /**
     * Execute the ARB program of ActionNode's to standard output using execute().
     * In order to execute the ActioNodes, a local SymbolTable must be created here
     * for use.
     */
    public void interpretProgram() {
        SymbolTable symbolTable = new SymbolTable();
        System.out.println("(ARB) interpreting program...");
        for(ActionNode actionNode: nodeList)
        {
            actionNode.execute(symbolTable);
        }
        System.out.println("(ARB) Symbol table:");
        System.out.print(symbolTable);
    }
    /**
     * Compile the ARB program using ActionNode's compile() into the
     * temporary MAQ instruction file.
     *
     * @throws IOException if there are issues working with the temp file
     */
    public void compileProgram() throws IOException {
        System.out.println("(ARB) compiling program to " + TMP_MAQ_FILE + "...");
        PrintWriter out = new PrintWriter(TMP_MAQ_FILE);
        for(ActionNode actionNode: nodeList)
        {
            actionNode.compile(out);
        }
        out.close();
    }

    /**
     * Takes the generated MAQ instruction file and assembles/executes
     * it using the Maquina machine.
     *
     * @throws FileNotFoundException if the MAQ file cannot be found.
     */
    public void executeProgram() throws FileNotFoundException {
        Maquina maquina = new Maquina();
        maquina.assemble(new Scanner(new File(TMP_MAQ_FILE)),false);
        maquina.execute();
    }

    /**
     * The main program runs either with no input (ARB program entered through standard
     * input), or with a file name that represents the ARB program.
     *
     * @param args command line arguments
     * @throws IOException if there are issues working with the ARB/MAQ files.
     */
    public static void main(String[] args) throws IOException {
        // determine ARB input source
        Scanner arbIn = null;
        boolean stdin = false;
        if (args.length == 0) {
            arbIn = new Scanner(System.in);
            stdin = true;
        } else if (args.length == 1) {
            arbIn = new Scanner(new File(args[0]));
        } else {
            System.out.println("Usage: java Arbelos filename.arb");
            System.exit(1);
        }

        // step 1: read ARB program into token list
        Arboles interpreter = new Arboles(arbIn, stdin);

        // step 2: parse and build the program from the token list
        interpreter.buildProgram();

        // step 3: display the program in infix
        interpreter.displayProgram();

        // step 4: interpret program
        interpreter.interpretProgram();

        // step 5: compile the program
        interpreter.compileProgram();

        // step 6: have machine execute compiled program
        interpreter.executeProgram();
    }
}
