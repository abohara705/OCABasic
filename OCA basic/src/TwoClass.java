/**
 * You can put two classes in the same file. When you do so at most one of the classes in the file is allowed to be public
 */
public class TwoClass {
    private String name;

    public static void main(String[] sam) {
        System.out.println("Hello There!");
    }
}

class DefaultClass{

}

/*
NOTE:
keyword static, binds a method to its class so it can be called by just the class name, as in.
nonstatic main() method might as well be invisible from the point of view of the JVM
keyword void, represents the return type. it's good practice to use void for methods that change an object's state.
you can write, String[] args, String args[], String args, the compiler accepts any of these
the variable name args hints that this list contains values that were read in (arguments) when the JVM started.
 */