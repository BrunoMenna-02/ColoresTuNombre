package contacto;

import java.util.ArrayList;
import java.util.Scanner;

public class ContactoApp {

    public static void main(String[] args) {
        ArrayList<Contacto> contacto = new ArrayList<>();
        System.out.println("Conatcto-Manager - Version Final");
        System.out.println("Contact Manager - Versión inicial");

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1) Agregar contacto");
            System.out.println("2) Listar");
            System.out.println("0) Salir");
            String option = sc.nextLine();
            if (option.equals("1")) {
                System.out.print("Nombre: ");
                String n = sc.nextLine();

                System.out.print("Teléfono: ");
                String p = sc.nextLine();
                System.out.print("Email: ");
                String e = sc.nextLine();
                contacto.add(new Contacto(n, p, e));
                System.out.println("Contacto agregado.\n");
            }
            if (option.equals("2")) {
                System.out.println("Listado de contactos:");
                for (Contacto c : contacto) {
                    System.out.println(c);
                }
            }
            if (option.equals("0")) {
                break;
            }
        }
        int option = 0;
        do {
            System.out.println("\n=== Contact Manager ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Listar contactos");
            System.out.println("3. Guardar contactos en archivo");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");
            option = Integer.parseInt(sc.nextLine());
            switch (option) {
                case 1:
                    addContact(sc);
                    break;
                case 2:
                    listContacts();
                    
                    break;
                case 3:
                    saveContacts();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (option != 0);
    }

    private static void addContact(Scanner sc) {
        System.out.print("Nombre: ");
        String name = sc.nextLine();
        System.out.print("Teléfono: ");
        String phone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        contacto.add(new Contacto(name, phone, email));
        System.out.println("Contacto agregado.");
    }

    
 private static void listContacts() {
        System.out.println("\n--- Lista de contactos ---");
        for (Contacto c : contacto) {
            System.out.println(c);
        }
    }

    private static void saveContacts() {
        ContactStorage.saveToFile(contacto);
    }
}




