// import java.util.*                //imports java.uitl.Random among other things. * is the wildcard that matches all classes in the package
// The wildcard doesn't import child packages, fields, methods. it imports only classes
// Listing the classes used makes the code easier to read.
import java.util.Random;                                                        //import tells us where to find Random

public class ImportExample {
    public static void main(String[] args) {
        Random r = new Random();
        System.out.println(r.nextInt(10));
    }
}
