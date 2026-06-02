package de.schulung.mavendemo;

import org.fusesource.jansi.Ansi;

public class JansiMain {
    public static void main(String[] args) {
        System.out.print(Ansi.ansi().fg(Ansi.Color.BLUE));
        System.out.print("Hello");
        System.out.print(Ansi.ansi().reset());
        System.out.println(" World!");
    }
}
