/* java.lang -> It is a package that is automatically (implicitly) imported by default.
   It contains the System class and other fundamental classes required for Java.
*/

import java.io.IOException; // System.in.read() can throw this exception, so it must be handled or declared.
import java.io.InputStreamReader ;
import java.io.BufferedReader ;
 
public class IO { 
    // console IO 
    
    public static void main(String[] args) throws IOException { // Part of exception handling 
    
    // --- Byte Stream Hierarchies (8-bit bytes) ---
    // Abstract Class: InputStream
    //   - Declares the abstract method: read();
    //   - Subclasses that implement read():
    //       * FileInputStream
    //       * ByteArrayInputStream
    //       * BufferedInputStream
    //       * DataInputStream
    //
    // Abstract Class: OutputStream
    //   - Subclasses:
    //       * FileOutputStream
    //       * ByteArrayOutputStream
    //       * BufferedOutputStream
    //       * PrintStream
    // ---------------------------------------------

    // Stream -> A continuous flow of data in Java.
    // Everything discussed here pertains to standard console input and output.
    // Note: PrintStream is a subclass of OutputStream. InputStream is an abstract class.

    // Output -> Data flowing out of the program (performs write operations to the console, network, files, etc.)
    
        // 'out' is a reference variable of type PrintStream (it points to a PrintStream object).
        // println() is a method belonging to the PrintStream class.
        // System is a class inside the java.lang package.
        // System.out -> Means 'out' is a static reference variable of type PrintStream defined in the System class.

        // The PrintStream class contains these output methods:
        // 'out' represents standard output (typically the console display).
        System.out.println("hello");  // Prints text and appends a new line character at the end.
        System.out.print("hello");    // Prints text without adding a new line. 
        System.out.printf("hello");   // Used for formatted output (similar to C's printf).

        // 'err' is also a reference variable pointing to a PrintStream object.
        // 'err' represents standard error; it is used specifically for error messages to separate them from standard output logs.
        System.err.println("hello");


    // Input -> Data flowing into the program (performs read operations from the console, network, files, etc.)

        // Similarly, for input functionality, the Java System class has a static reference variable named 'in' of type InputStream.

        // The InputStream class contains input-related methods.
        // Behind the scenes, the JVM assigns a BufferedInputStream to System.in, which actually implements the read() behavior.

        // By default, the read() method takes input from standard input (the keyboard).
        // The read() method returns an 'int' representing the ASCII/byte value of the input. 
        // It reads only a single byte at a time.
        // If multiple bytes (characters) are entered, the first byte is read, and the rest remain queued in the input buffer.
        
        // Example: User types "Pawan" -> The buffer holds: ['P', 'a', 'w', 'a', 'n', '\n']
        // The first read() call only extracts 'P' (returning 80), while ['a', 'w', 'a', 'n', '\n'] stay in the input buffer.
        
        int x = System.in.read(); 
        System.out.println(x); // Prints the integer (ASCII) value.
        
        // We can explicitly cast the integer back to a character to see the actual letter:
        System.out.println((char) x); 

        // Using a loop to read all remaining bytes in the buffer until a newline is encountered:
        String s = "";
        int asciiC = 0; 
            
        while (asciiC != (int) '\n') { 
            asciiC = System.in.read(); 
            
            // Skip the carriage return (13) and newline (10) characters to keep the resulting string clean
            if (asciiC != 13 && asciiC != 10) { 
                s += (char) asciiC; // Cast to char before appending to the string
            }
        }
        System.out.println(s);


    // --- Character Stream Hierarchies (16-bit Unicode Characters) ---
    // To overcome the limitations of reading single bytes and constantly typecasting, 
    // Java introduced Character Streams (Reader/Writer classes). 
    // This is the preferred, efficient approach for parsing strings, especially when handling large inputs for DSA problems.
    //
    // Abstract Class: Reader
    //   - Subclasses:
    //       * InputStreamReader (Acts as a bridge: converts byte streams into character streams)
    //       * BufferedReader (Wraps a Reader to buffer characters, allowing efficient reading via readLine())
    //       * FileReader (Convenience class for reading character files)
    //       * CharArrayReader
    //
    // Abstract Class: Writer
    //   - Subclasses:
    //       * OutputStreamWriter (Acts as a bridge: converts character streams into byte streams)
    //       * BufferedWriter (Provides efficient character writing)
    //       * FileWriter 
    //       * PrintWriter (Similar to PrintStream, but for character streams)
    // ----------------------------------------------------------------
        InputStreamReader isr = new InputStreamReader (System.in);
        BufferedReader br = new BufferedReader (isr);
        String name = br.readLine();
        System. out. println (name) ;

    // readLine function of BufferedReader retuns only String so we need to convert input to in our requied type by typecasing 

        String inputAge  = br.readLine() ; 
        int age = Integer.parseInt(inputAge) ; 
        System. out. println (age + 10 ) ;
    } 
   
}