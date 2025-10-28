package machine;

import common.Errors;
import common.SymbolTable;
import machine.instructions.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;


/**
 * The machine can process/execute a series of low level MAQ instructions using
 * an instruction stack and symbol table.
 *
 * @author RIT CS
 * @author Eliana Durell
 */
public class Maquina{
    /** the push instruction */
    public final static String PUSH = "PUSH";
    /** the print instruction */
    public final static String PRINT = "PRINT";
    /** the store instruction */
    public final static String STORE = "STORE";
    /** the load instruction */
    public final static String LOAD = "LOAD";
    /** the negate instruction */
    public final static String NEGATE = "NEG";
    /** the square root instruction */
    public final static String SQUARE_ROOT = "SQRT";
    /** the add instruction */
    public final static String ADD = "ADD";
    /** the subtract instruction */
    public final static String SUBTRACT = "SUB";
    /** the multiply instruction */
    public final static String MULTIPLY = "MUL";
    /** the divide instruction */
    public final static String DIVIDE = "DIV";
    /** the modulus instruction */
    public final static String MODULUS = "MOD";

    /** the list of valid machine instructions */
    public static final List< String > OPERATIONS =
            List.of(
                    ADD,
                    DIVIDE,
                    LOAD,
                    MODULUS,
                    MULTIPLY,
                    NEGATE,
                    PUSH,
                    PRINT,
                    SQUARE_ROOT,
                    STORE,
                    SUBTRACT
            );

    /** the terminating character when reading machine instructions from user (not file) */
    private final static String EOF = ".";

//    private Maquina machine;
    private InstructionStack instructionStack;
    private SymbolTable symbolTable;
    private ArrayList<Instruction> instructionList;

    /**
     * Create a new machine, with an empty symbol table, instruction stack, and
     * list of instructions.
     */
    public Maquina() {
        instructionStack = new InstructionStack();
        symbolTable = new SymbolTable();
        instructionList = new ArrayList<>();
        /**
         * replace every instructionList with instructionStack
         * put commands into instructionStack
         * and then execute
         */
    }
    /**
     * Return the instruction stack.
     *
     * @return the stack
     */
    public InstructionStack getInstructionStack() {
        return instructionStack;
    }
    /**
     * Return the symbol table.
     *
     * @return the symbol table
     */
    public SymbolTable getSymbolTable() {
        return symbolTable;
    }
    /**
     * Assemble the machine instructions.
     *
     * @param maqIn the input source
     * @param stdin true if input is coming from standard input (for prompting)
     */
    public void assemble(Scanner maqIn, boolean stdin) {
        /**
         * user given data
         * when typed "." it will stop and execute
         * MUST IMPLEMENT
         */
        if (stdin) {
            System.out.print("🤖 ");
        }

        String[] fields;
        while(maqIn.hasNextLine())
        {
            fields = maqIn.nextLine().strip().split("\\s+");
            if(!OPERATIONS.contains(fields[0]))
            {
                if(!fields[0].equals(EOF))
                {
                    Errors.report(Errors.Type.ILLEGAL_INSTRUCTION, fields[0]);
                }
            }
            else if(fields[0].equals(ADD))
            {
                instructionList.add(new Add(this));
            }
            else if(fields[0].equals(DIVIDE))
            {
                instructionList.add(new Divide(this));
            }
            else if(fields[0].equals(LOAD))
            {
                instructionList.add(new Load(fields[1], this));
            }
            else if(fields[0].equals(MODULUS))
            {
                instructionList.add(new Modulus(this));
            }
            else if(fields[0].equals(MULTIPLY))
            {
                instructionList.add(new Multiply(this));
            }
            else if(fields[0].equals(NEGATE))
            {
                instructionList.add(new Negate(this));
            }
            else if(fields[0].equals(PRINT))
            {
                instructionList.add(new Print(this));
            }
            else if(fields[0].equals(PUSH))
            {
                instructionList.add(new Push( Integer.parseInt(fields[1]), this));
            }
            else if(fields[0].equals(SQUARE_ROOT))
            {
                instructionList.add(new SquareRoot(this));
            }
            else if(fields[0].equals(STORE))
            {
                instructionList.add(new Store(fields[1], this));
            }
            else if(fields[0].equals(SUBTRACT))
            {
                instructionList.add(new Subtract(this));
            }
            if (stdin) {
                System.out.print("🤖 ");
            }
            if(fields[0].equals(EOF))
            {
                break;
            }
        }
        System.out.println("(MAQ) Machine instructions:");
        for(Instruction s: instructionList)
        {
            System.out.println(s);
        }
    }

    /**
     * Executes each assembled machine instruction in order.  When completed it
     * displays the symbol table and the instruction stack.
     */
    public void execute() {
        System.out.println("(MAQ) Executing...");
        for(Instruction s: instructionList) {
            s.execute();
        }

        System.out.println("(MAQ) Completed execution!");
        System.out.println("(MAQ) Symbol table:");
        System.out.print( symbolTable.toString() );
        System.out.println( instructionStack.toString() );
    }

    /**
     * The main method.  Machine instructions can either be specified from standard input
     * (no command line), or from a file (only argument on command line).  From
     * here the machine assembles the instructions and then executes them.
     *
     * @param args command line argument (optional)
     * @throws FileNotFoundException if the machine file is not found
     */
    public static void main(String[] args) throws FileNotFoundException {
        // determine input source
        Scanner maqIn = null;
        boolean stdin = false;
        if (args.length == 0) {
            maqIn = new Scanner(System.in);
            stdin = true;
        } else if (args.length == 1){
            maqIn = new Scanner(new File(args[0]));
        } else {
            System.out.println("Usage: java Maquina [filename.maq]");
            System.exit(1);
        }

        Maquina machine = new Maquina();
        machine.assemble(maqIn, stdin);     // assemble the machine instructions
        machine.execute();                  // execute the program
        maqIn.close();
    }
}
