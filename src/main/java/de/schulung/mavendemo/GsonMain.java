package de.schulung.mavendemo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import de.schulung.mavendemo.people.Address;
import de.schulung.mavendemo.people.Person;

public class GsonMain {
    public static void main(String[] args) {

        // Erstellen einer Adresse
        Address a = new Address("Hauptstrasse", 12, "20045", "Hamburg", "Germany");

        // Erstellen eines Person-Objektes
        Person p = new Person("Paul", "Schneider", 25, a);

        GsonBuilder gsonBuilder = new GsonBuilder();
//        gsonBuilder.setPrettyPrinting();

        // Erstellen eines neuen Converters um Objekte in Strings umzuwandeln
        Gson gson = gsonBuilder.create();

        // Das Objet wird direkt auf der Konsole ausgeben. Da keine toString() implementiert ist
        // zeigt Java nur die Objektreferenz an.
        System.out.println(p);

        // Objekt wird in String umgewandelt und speichern den String in String-Variable
        String pString = gson.toJson(p);

        // schön lesbarer String wird auf Konsole ausgegeben
        System.out.println(pString);

        // string wird mit Konverter zurück in ein Personen-Objekt umgewandelt
        // Wir müssen den String mit den Daten angeben UND die Klasse, die daraus erzeugt werden soll
        Person pJson = gson.fromJson(pString, Person.class);

        // Neues Objekt wird wieder auf Konsole ausgegeben ->
        // Nur Objekt-Referenz, aber auf andere Adresse!
        System.out.println(pJson);
    }
}
