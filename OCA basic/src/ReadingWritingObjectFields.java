public class ReadingWritingObjectFields {
    /*
    Reading a variable is known as getting it.
    Writing to a variable is known as setting it.
     */

    /*
    instance variable:
    It is a non-static field declared inside a class but outside any method, constructor, or block. Each object gets its own copy, so values are unique to each instance.
    It's created with the object and destroyed with the object. It lives on the heap, inside the object. It gets a default value (0, false, null) if you don't set one.
     */

    /*
    local variable:
     A local variable is declared inside a method, constructor, or block. Its scope is limited to that block. It holds temporary state, meaning intermediate values a method needs while it runs.
     It's created when execution enters the method or block, and destroyed when its exits. It has no default value, so you must initialize it before use.
     */

    int noEggs; //instance variable

    //you can even read and write while declaring instance variable
    String firstName = "Ben";
    String lastName = "Affleck";
    String fullName = firstName + " " + lastName;


    public static void main(String[] args) {
        ReadingWritingObjectFields swan = new ReadingWritingObjectFields();
        swan.noEggs = 1;
        System.out.println("no of eggs" + swan.noEggs);
        System.out.println();
    }

}
