/*
To create instances of object all you have to do is write new before it. for example
Random r = new Random();
First you declare the type that you'll be creating (Random) and give the variable a name r. This gives java a place to store a reference to the object. Then you write new Random() to actually create an object.
Random looks like a method since it is followed by parentheses. It's called a constructor, which is special type of method that creates a new object.
 */
public class CreatingObjects {
    public CreatingObjects(){
        System.out.println("in constructor.");
    }
}

/*
NOTE:
2 points to note about constructor:
    1. name of the constructor matches the name of the class
    2. there is no return type.
  The purpose of a constructor is to initialize fields, although you can put any code in there.
  Another way to initialize fields is to do so directly on the line on which they're declared. Below is both approaches
 */

class Chicken {
    int numEggs = 0; //initialize on line
    String name;

    public Chicken() {
        name = "Chicks"; //initialize in constructor
    }
}

/*
NOTE:
For most classes, you don't have to code a constructor - the compiler will supply a "do nothing" default constructor for you.
 */
