package com.code;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Josue", 19, true, 1);
        Person person2 = new Person("Pepe", 25, false, 2);
        Person person3 = new Person("Pedro", 17, true, 3);
        // Gson gson = new Gson();
        // String json = gson.toJson(person);
        // System.out.println(json);
        /*
         * try (FileWriter writer = new FileWriter("person.json")) {
         * gson.toJson(person, writer);
         * } catch (IOException e) {
         * System.out.println("Error al escribir el archivo");
         * }
         */

        /*
         * try (FileReader reader = new FileReader("person.json")) {
         * Type type = new TypeToken<ArrayList<Person>>() {
         * }.getType();
         * List<Person> people = gson.fromJson(reader, type);
         * for (Person p : people) {
         * System.out.println(p.getName());
         * }
         * } catch (IOException e) {
         * System.out.println("Error al leer el archivo");
         * }
         */

        PersonFileManager manager = new PersonFileManager();

        // ya estan insertados
        // manager.insert(person);
        // manager.insert(person2);
        // manager.insert(person3);

        System.out.println("Person with id 1: " + manager.getById(1).getName());

        manager.update(new Person("Josu", 20, true, 1));
        System.out.println("Person who was updated: " + manager.getById(1));

        System.out.println();

        System.out.println("People on the list;");
        List<Person> people = manager.readAll();
        for (Person p : people) {
            System.out.print(p.getName() + ", ");
        }

        manager.delete(3);
    }
}