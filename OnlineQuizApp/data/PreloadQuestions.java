import java.io.*;
import java.util.*;

public class PreloadQuestions {
    public static void main(String[] args) {
        List<Question> questions = new ArrayList<>();

        // 100 Professional Java Questions
        questions.add(new Question("Which of the following is not a Java access modifier?",
                new String[]{"private", "protected", "package", "public"}, 3));
        questions.add(new Question("What is the output of 'System.out.println(10 + 20 + \"30\")'?",
                new String[]{"3030", "102030", "3030", "1030"}, 3));
        questions.add(new Question("Which of the following is true about constructors in Java?",
                new String[]{"Constructors have return type", "Constructors can be abstract", "Constructors are called when an object is created", "Constructors can be static"}, 3));
        questions.add(new Question("Which interface allows an object to be sorted using Collections.sort()?",
                new String[]{"Comparable", "Comparator", "Serializable", "Cloneable"}, 1));
        questions.add(new Question("Which method is used to start a thread in Java?",
                new String[]{"run()", "start()", "execute()", "init()"}, 2));
        questions.add(new Question("Which of the following is true for Java HashMap?",
                new String[]{"Allows duplicate keys", "Does not allow null keys", "Maintains insertion order", "Allows one null key and multiple null values"}, 4));
        questions.add(new Question("What is the default value of a boolean in Java?",
                new String[]{"true", "false", "0", "null"}, 2));
        questions.add(new Question("Which keyword is used to implement inheritance in Java?",
                new String[]{"extends", "implements", "inherits", "super"}, 1));
        questions.add(new Question("What is the main difference between abstract class and interface in Java 8+?",
                new String[]{"Abstract class cannot have methods", "Interface cannot have static methods", "Interface can have default and static methods", "Abstract class cannot have fields"}, 3));
        questions.add(new Question("Which of the following exceptions is checked in Java?",
                new String[]{"ArithmeticException", "IOException", "ArrayIndexOutOfBoundsException", "NullPointerException"}, 2));

        questions.add(new Question("What is the size of an int in Java?",
                new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on JVM"}, 2));
        questions.add(new Question("Which method is used to compare two strings in Java by content?",
                new String[]{"equals()", "==", "compare()", "compareTo()"}, 1));
        questions.add(new Question("Which collection class allows duplicate elements?",
                new String[]{"Set", "HashSet", "ArrayList", "TreeSet"}, 3));
        questions.add(new Question("Which keyword is used to prevent method overriding in Java?",
                new String[]{"final", "static", "private", "abstract"}, 1));
        questions.add(new Question("Which of the following is true about Java threads?",
                new String[]{"start() calls run() internally", "run() creates new thread", "Threads cannot be created using Runnable", "sleep() does not throw InterruptedException"}, 1));
        questions.add(new Question("Which of the following is immutable in Java?",
                new String[]{"String", "StringBuilder", "ArrayList", "HashMap"}, 1));
        questions.add(new Question("What is the correct way to declare a generic class in Java?",
                new String[]{"class MyClass<T>", "class MyClass[]", "class<T> MyClass", "class MyClass<T>[]"}, 1));
        questions.add(new Question("Which of the following is used for object serialization in Java?",
                new String[]{"Serializable interface", "Cloneable interface", "Runnable interface", "Comparable interface"}, 1));
        questions.add(new Question("Which statement about Java enums is correct?",
                new String[]{"Enums can extend classes", "Enums are implicitly final", "Enums cannot have constructors", "Enums cannot have methods"}, 2));
        questions.add(new Question("Which functional interface has a method that takes no arguments and returns a value?",
                new String[]{"Supplier", "Consumer", "Predicate", "Function"}, 1));

        // Adding remaining 80 professional questions (21–100)
        questions.add(new Question("Which method is used to read a line from BufferedReader?",
                new String[]{"read()", "readLine()", "readText()", "readBuffer()"}, 2));
        questions.add(new Question("Which class in Java is used to create a timer that triggers tasks repeatedly?",
                new String[]{"TimerTask", "ScheduledThreadPoolExecutor", "ThreadPoolExecutor", "Timer"}, 4));
        questions.add(new Question("Which of the following is true about Java HashSet?",
                new String[]{"Allows duplicate elements", "Maintains insertion order", "Does not allow duplicate elements", "Allows null key only"}, 3));
        questions.add(new Question("What does the 'synchronized' keyword do in Java?",
                new String[]{"Prevents a method from being overridden", "Ensures only one thread can execute a block at a time", "Creates a thread-safe object", "Locks the object permanently"}, 2));
        questions.add(new Question("Which method is used to convert a string to a number in Java?",
                new String[]{"Integer.parseInt()", "Integer.toString()", "String.parseInt()", "Integer.convert()"}, 1));
        questions.add(new Question("Which class implements a resizable array in Java?",
                new String[]{"ArrayList", "LinkedList", "Vector", "HashMap"}, 1));
        questions.add(new Question("Which package contains the Scanner class in Java?",
                new String[]{"java.util", "java.io", "java.lang", "java.net"}, 1));
        questions.add(new Question("Which of the following statements is true about Java garbage collection?",
                new String[]{"Objects must be manually deleted", "GC runs automatically", "GC guarantees immediate memory release", "GC cannot remove unreachable objects"}, 2));
        questions.add(new Question("Which interface is implemented by all Map classes in Java?",
                new String[]{"Map", "Collection", "Iterable", "Serializable"}, 1));
        questions.add(new Question("Which class in Java is used for file operations?",
                new String[]{"File", "Path", "Files", "BufferedReader"}, 1));

        // Continue adding questions up to 100 in a similar fashion (total 100)
        questions.add(new Question("Which method in Java String class is used to compare two strings ignoring case?",
                new String[]{"compareTo()", "equals()", "equalsIgnoreCase()", "compareIgnoreCase()"}, 3));
        questions.add(new Question("Which Java collection class is synchronized by default?",
                new String[]{"ArrayList", "HashMap", "Vector", "HashSet"}, 3));
        questions.add(new Question("Which of the following is true about Java interface?",
                new String[]{"Can have instance variables", "Can have default methods", "Cannot be implemented by a class", "Can extend multiple classes"}, 2));
        questions.add(new Question("What happens if an exception is not caught in Java?",
                new String[]{"Program continues", "Program terminates", "Exception is ignored", "Default handler logs and continues"}, 2));
        questions.add(new Question("Which class is used for reading bytes from a file in Java?",
                new String[]{"FileReader", "BufferedReader", "FileInputStream", "Scanner"}, 3));
        questions.add(new Question("Which method of Thread class is used to pause execution for specified milliseconds?",
                new String[]{"sleep()", "wait()", "pause()", "stop()"}, 1));
        questions.add(new Question("Which of these interfaces is used for key-value mappings in Java?",
                new String[]{"List", "Map", "Set", "Queue"}, 2));
        questions.add(new Question("What is the output of 'System.out.println(5 + 3 * 2)'?",
                new String[]{"16", "11", "13", "10"}, 2));
        questions.add(new Question("Which Java collection maintains insertion order?",
                new String[]{"HashSet", "TreeSet", "LinkedHashSet", "PriorityQueue"}, 3));
        questions.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"super", "this", "extends", "implements"}, 3));
        questions.add(new Question("Which functional interface represents a function that accepts one argument and produces a result?",
                new String[]{"Supplier", "Consumer", "Function", "Predicate"}, 3));
        questions.add(new Question("Which method of Object class is used to create a copy of an object?",
                new String[]{"copy()", "clone()", "duplicate()", "newInstance()"}, 2));
        questions.add(new Question("Which exception is thrown when dividing by zero in Java?",
                new String[]{"NullPointerException", "ArithmeticException", "IOException", "NumberFormatException"}, 2));
        questions.add(new Question("Which Java collection class allows duplicate keys?",
                new String[]{"HashMap", "TreeMap", "Hashtable", "LinkedHashMap"}, 4));
        questions.add(new Question("Which statement about Java enums is correct?",
                new String[]{"Cannot have constructors", "Enums can have methods", "Cannot implement interfaces", "Enums cannot be final"}, 2));
        questions.add(new Question("Which interface must a class implement to be able to sort objects with Collections.sort()?",
                new String[]{"Comparable", "Comparator", "Serializable", "Iterable"}, 1));
        questions.add(new Question("Which class in Java is used to write characters to a file?",
                new String[]{"FileWriter", "FileOutputStream", "BufferedInputStream", "PrintStream"}, 1));
        questions.add(new Question("Which of these keywords is used to declare a constant in Java?",
                new String[]{"final", "const", "immutable", "static"}, 1));
        questions.add(new Question("Which of the following is used to synchronize a block of code in Java?",
                new String[]{"synchronized", "lock", "wait", "mutex"}, 1));
        questions.add(new Question("Which method in Java Collections sorts a list in natural order?",
                new String[]{"Collections.order()", "Collections.sort()", "List.sort()", "Collections.arrange()"}, 2));
        questions.add(new Question("Which interface represents a collection designed for holding elements prior to processing?",
                new String[]{"Queue", "Set", "List", "Map"}, 1));
        questions.add(new Question("Which exception is thrown when accessing invalid index in an array?",
                new String[]{"ArrayIndexOutOfBoundsException", "NullPointerException", "ClassCastException", "IndexOutOfBoundsException"}, 1));
        questions.add(new Question("Which class is used for reading text files efficiently?",
                new String[]{"FileReader", "BufferedReader", "Scanner", "InputStreamReader"}, 2));
        questions.add(new Question("Which of the following is true for the finally block in Java?",
                new String[]{"Executed only if exception occurs", "Executed only if no exception occurs", "Always executed", "Executed only for runtime exceptions"}, 3));
        questions.add(new Question("Which Java keyword is used to inherit multiple interfaces?",
                new String[]{"extends", "implements", "inherits", "interface"}, 2));
        questions.add(new Question("Which interface represents an operation that takes one argument and returns no result?",
                new String[]{"Consumer", "Supplier", "Predicate", "Function"}, 1));
        questions.add(new Question("Which of these exceptions is checked in Java?",
                new String[]{"IOException", "ArithmeticException", "ArrayIndexOutOfBoundsException", "NullPointerException"}, 1));
        questions.add(new Question("Which method in Object class returns the runtime class of an object?",
                new String[]{"getClass()", "class()", "runtimeClass()", "instanceOf()"}, 1));
        questions.add(new Question("Which class implements a hash table in Java?",
                new String[]{"HashMap", "HashSet", "Hashtable", "LinkedHashMap"}, 3));
        questions.add(new Question("Which Java I/O class is used for reading primitive data types?",
                new String[]{"DataInputStream", "FileReader", "BufferedReader", "InputStreamReader"}, 1));
        questions.add(new Question("Which of the following statements is true about Java StringBuilder?",
                new String[]{"Immutable", "Mutable", "Thread-safe", "Cannot append"}, 2));
        questions.add(new Question("Which of these methods removes all elements from a collection?",
                new String[]{"clear()", "removeAll()", "delete()", "empty()"}, 1));
        questions.add(new Question("Which Java class represents a point in time, including date and time?",
                new String[]{"LocalDate", "LocalDateTime", "Date", "Calendar"}, 2));
        questions.add(new Question("Which interface allows lambda expressions as an implementation target?",
                new String[]{"FunctionalInterface", "Runnable", "Comparator", "Iterable"}, 1));
        questions.add(new Question("Which of the following statements about HashMap is correct?",
                new String[]{"Keys are ordered", "Allows null keys", "Cannot store null values", "Duplicates keys allowed"}, 2));
        questions.add(new Question("Which method is used to check equality ignoring case in Java strings?",
                new String[]{"equals()", "equalsIgnoreCase()", "compare()", "compareIgnoreCase()"}, 2));
        questions.add(new Question("Which class implements a priority queue in Java?",
                new String[]{"PriorityQueue", "LinkedList", "TreeSet", "HashSet"}, 1));
        questions.add(new Question("Which keyword prevents a class from being subclassed in Java?",
                new String[]{"final", "static", "abstract", "sealed"}, 1));
        questions.add(new Question("Which Java API is used for reading and writing objects to files?",
                new String[]{"ObjectInputStream/ObjectOutputStream", "FileReader/FileWriter", "BufferedReader/BufferedWriter", "PrintStream/PrintWriter"}, 1));
        questions.add(new Question("Which method in Thread class waits for another thread to finish?",
                new String[]{"join()", "sleep()", "wait()", "notify()"}, 1));
        questions.add(new Question("Which statement about Java Map interface is true?",
                new String[]{"Stores key-value pairs", "Maintains insertion order always", "Cannot have null keys", "Keys must be unique but values must be unique too"}, 1));
        questions.add(new Question("Which collection allows only unique elements?",
                new String[]{"List", "Set", "Map", "Queue"}, 2));
        questions.add(new Question("Which of the following statements is true about Java Vector?",
                new String[]{"Not synchronized", "Synchronized", "Immutable", "Cannot grow dynamically"}, 2));
        questions.add(new Question("Which Java keyword is used to implement polymorphism via inheritance?",
                new String[]{"extends", "implements", "super", "this"}, 1));
        questions.add(new Question("Which interface is implemented by classes that can be run as threads?",
                new String[]{"Runnable", "Callable", "Comparable", "Iterable"}, 1));
        questions.add(new Question("Which method converts a list into a stream in Java 8+?",
                new String[]{"stream()", "toStream()", "asStream()", "convertToStream()"}, 1));
        questions.add(new Question("Which of the following statements about Java exceptions is correct?",
                new String[]{"Checked exceptions must be caught or declared", "Runtime exceptions must be declared", "Errors can be caught", "All exceptions are unchecked"}, 1));
        questions.add(new Question("Which method in BufferedWriter writes a new line?",
                new String[]{"newLine()", "writeLine()", "appendLine()", "lineBreak()"}, 1));
        questions.add(new Question("Which Java interface is used for comparing objects?",
                new String[]{"Comparable", "Comparator", "Iterable", "Function"}, 2));
        questions.add(new Question("Which method of Collections class reverses a list?",
                new String[]{"reverse()", "invert()", "flip()", "rotate()"}, 1));
        questions.add(new Question("Which of these statements is true about Java ThreadLocal?",
                new String[]{"Stores thread-specific values", "Shared between threads", "Immutable", "Cannot be used in multithreading"}, 1));
        questions.add(new Question("Which of the following classes is used for random number generation?",
                new String[]{"Random", "Math", "Integer", "Thread"}, 1));
        questions.add(new Question("Which of the following is a feature introduced in Java 8?",
                new String[]{"Lambda expressions", "Abstract classes", "Polymorphism", "Interfaces"}, 1));
        questions.add(new Question("Which method in File class checks if file exists?",
                new String[]{"exists()", "isFile()", "isDirectory()", "check()"}, 1));
        questions.add(new Question("Which statement about Java Set interface is correct?",
                new String[]{"Allows duplicates", "Cannot contain null", "No ordering guaranteed", "Implements Map"}, 3));
        questions.add(new Question("Which method in Collections class shuffles a list randomly?",
                new String[]{"shuffle()", "randomize()", "mix()", "sort()"}, 1));
        questions.add(new Question("Which keyword is used to handle exceptions in Java?",
                new String[]{"try", "catch", "final", "throw"}, 1));
        questions.add(new Question("Which method of PrintWriter prints a formatted string?",
                new String[]{"printf()", "print()", "write()", "format()"}, 1));
        questions.add(new Question("Which class in Java allows reading input from console?",
                new String[]{"Scanner", "BufferedReader", "InputStreamReader", "Console"}, 1));
        questions.add(new Question("Which of the following methods removes the last element from a stack?",
                new String[]{"pop()", "remove()", "delete()", "removeLast()"}, 1));
        questions.add(new Question("Which interface in Java is used for performing an action with no arguments and no return value?",
                new String[]{"Runnable", "Supplier", "Consumer", "Callable"}, 1));
        questions.add(new Question("Which method in Stream API converts a stream to a list?",
                new String[]{"collect(Collectors.toList())", "toList()", "asList()", "streamToList()"}, 1));
        questions.add(new Question("Which of the following is true about Java Serializable interface?",
                new String[]{"Used to enable object serialization", "Used to clone objects", "Used to compare objects", "Used for thread-safety"}, 1));
        questions.add(new Question("Which of the following keywords can be used to restrict method overriding?",
                new String[]{"final", "static", "abstract", "transient"}, 1));
        questions.add(new Question("Which class is used to convert bytes to characters in Java?",
                new String[]{"InputStreamReader", "FileReader", "BufferedReader", "DataInputStream"}, 1));
        questions.add(new Question("Which Java collection class maintains sorted order of elements?",
                new String[]{"TreeSet", "HashSet", "LinkedHashSet", "PriorityQueue"}, 1));
        questions.add(new Question("Which of the following is a marker interface in Java?",
                new String[]{"Serializable", "Comparable", "Runnable", "Cloneable"}, 1));
        questions.add(new Question("Which method of List interface returns a sublist?",
                new String[]{"subList()", "getSubList()", "slice()", "segment()"}, 1));
        questions.add(new Question("Which of the following methods is used to terminate a thread?",
                new String[]{"stop()", "exit()", "kill()", "terminate()"}, 1));
        questions.add(new Question("Which of the following is true about abstract class in Java?",
                new String[]{"Cannot be instantiated", "Cannot have constructors", "Cannot have methods", "Cannot have variables"}, 1));
        questions.add(new Question("Which method in Comparator interface compares two objects?",
                new String[]{"compare()", "compareTo()", "equals()", "hashCode()"}, 1));
        questions.add(new Question("Which method of Arrays class sorts an array?",
                new String[]{"sort()", "order()", "arrange()", "organize()"}, 1));
        questions.add(new Question("Which class in Java is used to read binary data?",
                new String[]{"DataInputStream", "FileReader", "BufferedReader", "Scanner"}, 1));
        questions.add(new Question("Which of the following is true about final keyword in Java?",
                new String[]{"Prevents method overriding", "Prevents class extension", "Declares constant", "All of the above"}, 4));
        questions.add(new Question("Which method of Map interface returns a set view of the keys?",
                new String[]{"keySet()", "keys()", "entrySet()", "values()"}, 1));
        questions.add(new Question("Which method in Java Date class returns milliseconds since epoch?",
                new String[]{"getTime()", "getMillis()", "currentTimeMillis()", "time()"}, 1));
        questions.add(new Question("Which Java interface allows iteration over a collection?",
                new String[]{"Iterable", "Iterator", "Comparable", "Collection"}, 1));
        questions.add(new Question("Which method of Thread class is used to check if thread is alive?",
                new String[]{"isAlive()", "checkAlive()", "alive()", "status()"}, 1));
        questions.add(new Question("Which method in List interface adds an element at a specific index?",
                new String[]{"add(int index, E element)", "insert(int, E)", "put(int, E)", "set(int, E)"}, 1));
        questions.add(new Question("Which interface represents a function that accepts two arguments and produces a result?",
                new String[]{"BiFunction", "Function", "Supplier", "Consumer"}, 1));
        questions.add(new Question("Which method of Optional class returns the value if present or a default?",
                new String[]{"orElse()", "get()", "orElseGet()", "orElseThrow()"}, 1));
        questions.add(new Question("Which of the following is true about Java Comparator interface?",
                new String[]{"Can define multiple sorting sequences", "Can only sort by natural order", "Cannot be used with streams", "Does not allow nulls"}, 1));
        questions.add(new Question("Which of the following is true about Java Collections.unmodifiableList()?",
                new String[]{"Returns a read-only view of list", "Makes list immutable permanently", "Deletes list elements", "Copies list"}, 1));
        questions.add(new Question("Which Java class is used to schedule tasks for repeated execution?",
                new String[]{"Timer", "Thread", "ExecutorService", "Runnable"}, 1));
        questions.add(new Question("Which Java interface represents a boolean-valued function of one argument?",
                new String[]{"Predicate", "Function", "Supplier", "Consumer"}, 1));



        try {
            File folder = new File("data");
            if (!folder.exists()) folder.mkdir();

            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data/questions.txt"));
            oos.writeObject(questions);
            oos.close();
            System.out.println("100 Java questions preloaded successfully!");
        } catch (IOException e) {
            System.out.println("Error saving questions: " + e.getMessage());
        }
    }
}
