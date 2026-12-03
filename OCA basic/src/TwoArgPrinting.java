public class TwoArgPrinting {
    public static void main(String[] args) {
        System.out.println(args[0]);
        System.out.println(args[1]);
    }
}

/*
 *If you want to use spaces inside an argument, you need to use quotes as in the example. java Zoo "San Diego" Zoo
 * All command-line arguments are treated as String objects, even if they represent another data type.
 */
