package com.mycompany.app;

/**
 * Hello world!
 */
public class App
{

    private final String message = "Hello World!";

    public App() {}

/**
            * The main entry point of the application.
            * Prints the message returned by {@link #getMessage()} to the standard output.
            *
            * @param args command line arguments (not used)
            */
           public static void main(String[] args) {
               System.out.println(new App().getMessage());
           }

    private final String getMessage() {
        return message;
    }

}
