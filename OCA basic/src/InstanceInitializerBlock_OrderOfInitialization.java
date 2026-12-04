public class InstanceInitializerBlock_OrderOfInitialization {

    /*
    Code inside braces is called code block. Sometime code block is inside method so when method is called, the code block is called.
    Other times, code blocks appear outside method. These are called instance initializer.
     */

    /*
    REMEMBER:
    1. Fields and instance initializer blocks are run in the order in which they appear in the file.
    2. The constructor is run after fields and instance initializer blocks have run.
    Order matters for the fields and blocks of code. You can't refer to a variable before it has been initialized.
     */

    String firstName = "Ben";
    {
        System.out.println("setting fields.");
    }

    public InstanceInitializerBlock_OrderOfInitialization() {
        firstName = "Affleck";
        System.out.println("setting constructor.");
    }

    public static void main(String[] args) {
        InstanceInitializerBlock_OrderOfInitialization chick = new InstanceInitializerBlock_OrderOfInitialization();
        System.out.println(chick.firstName);
    }

}
