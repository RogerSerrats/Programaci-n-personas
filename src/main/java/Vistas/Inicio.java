/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Vistas;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;
import Modelo.Persona;
import Modelo.Cliente;
import Modelo.Empleado;

/**
 *
 * @author MANBIR
 */
public class Inicio {

    private static ArrayList<Persona> personas = new ArrayList<>();

    /**
     *
     * @param args the command line arguments
     */
    public static String comprobarIdPersonaExiste() {
        Scanner scanner = new Scanner(System.in);
        String idPersona = scanner.nextLine();

        for (Persona persona : personas) {
            if (persona.getIdPersona().equalsIgnoreCase(idPersona)) {
                return null;
            }
        }
        return idPersona;
    }

    public static String comprobarIdPersona() {
        Scanner scanner = new Scanner(System.in);
        String idPersona = scanner.nextLine();

        for (Persona persona : personas) {
            if (persona.getIdPersona().equalsIgnoreCase(idPersona)) {
                return idPersona;
            }
        }
        return null;
    }

    public static int menu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--------------------");
        System.out.println("1. Dar de alta");
        System.out.println("2. Dar de baja");
        System.out.println("3. Modificar");
        System.out.println("4. Mostrar");
        System.out.println("5. Buscar");
        System.out.println("0. Salir");
        System.out.println("--------------------");

        System.out.print("Eliga una opcion: ");
        int opc = scanner.nextInt();
        return opc;
    }

    public static void main(String[] args) {
        int opc;

        do {
            opc = menu();
            switch (opc) {
                case 1:
                    darAlta();
                    break;
                case 2:
                    darBaja();
                    break;
                case 3:
                    modificar();
                    break;
                case 4:
                    mostrar();
                    break;
                case 5:
                    buscar();
                    break;
                case 0:
                    System.out.println("Saliendo del programa.");
                    break;
            }
        } while (opc != 6);
    }

    public static void darAlta() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.println("Genero (M/F): ");
        char genero = scanner.next().charAt(0);
        System.out.println("Edad: ");
        int edad = scanner.nextInt();
        System.out.println("Direccion: ");
        Scanner sc = new Scanner(System.in);
        String direccion = sc.nextLine();
        System.out.println("ID de la persona: ");
        String idPersona = comprobarIdPersonaExiste();
        if (idPersona == null) {
            System.out.println("Este ID de la persona ya existe.");
            return;
        }

        System.out.println("¿Se esta dando de alta a un cliente o empleado? ");
        String tipoPersona = sc.nextLine().toLowerCase();
        switch (tipoPersona) {
            case "cliente":
                    System.out.println("ID del cliente: ");
                    String idCliente = scanner.nextLine();
                    Date fechaRegistro = new Date();
                    System.out.println("Es VIP (true/false):");
                    boolean vip = scanner.nextBoolean();

                    Persona cliente = new Cliente(nombre, genero, edad, direccion, idPersona, idCliente, fechaRegistro, vip);
                    personas.add(cliente);
                    System.out.println("Cliente añadido con exito");
                    break;
            case "empleado":
                    System.out.println("ID del empleado: ");
                    String idEmpleado = scanner.nextLine();
                    System.out.println("Sueldo:");
                    double sueldo = scanner.nextDouble();

                    Persona empleado = new Empleado(nombre, genero, edad, direccion, idPersona, idEmpleado, sueldo);
                    personas.add(empleado);
                    System.out.println("Empleado añadido con exito");
                    break;
            default:
                    System.out.println("Por favor introduzca un tipo de usuario valido");
                    darAlta();
                    break;
        }
    }

    public static void darBaja() {
        System.out.println("ID de la persona  ");
        String idPersona = comprobarIdPersona();
        if (idPersona == null) {
            System.out.println("Esta persona no esta registrada");
            return;
        }
        for (Persona persona : personas) {
            if (persona.getIdPersona().equals(idPersona)) {
                personas.remove(persona);
                System.out.println("Persona dada de baja con exito");
                break;
            }
        }
    }

    public static void modificar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ID de la persona que quieres modificar: ");
        String idPersona = comprobarIdPersona();
        if (idPersona == null) {
            System.out.println("La persona que esta seleccionando no existe");
            return;
        }
        System.out.println("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.println("Genero (M/F): ");
        char genero = scanner.next().charAt(0);
        System.out.println("Edad: ");
        int edad = scanner.nextInt();
        System.out.println("Direccion: ");
        Scanner sc = new Scanner(System.in);
        String direccion = sc.nextLine();

        for (Persona persona : personas) {
            if (persona.getIdPersona().equalsIgnoreCase(idPersona)) {
                persona.setNombre(nombre);
                persona.setGenero(genero);
                persona.setEdad(edad);
                persona.setDireccion(direccion);
                int index = personas.indexOf(persona);
                personas.set(index, persona);
                System.out.println("Persona modificada con exito");
                break;
            }
        }
    }

    public static void mostrar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ID de la persona: ");
        String idPersona = comprobarIdPersona();
        if (idPersona == null) {
            System.out.println("Esta persona no existe");
            return;
        }
        for (Persona persona : personas) {
            if (persona.getIdPersona().equalsIgnoreCase(idPersona)) {
                
                System.out.println("Nombre: " + persona.getNombre());
                System.out.println("Genero: " + persona.getGenero());
                System.out.println("Edad: " + persona.getEdad());
                System.out.println("Direccion: " + persona.getDireccion());
                
                break;
            }
        }
    }

    public static void buscar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nombre de la persona: ");
        String nombre = scanner.nextLine();
        boolean existe = false;

        for (Persona persona : personas) {
            if (persona.getNombre().equalsIgnoreCase(nombre)) {
                existe = true;
                
                System.out.println("Nombre: " + nombre);
                System.out.println("Genero: " + persona.getGenero());
                System.out.println("Edad: " + persona.getEdad());
                System.out.println("Direccion: " + persona.getDireccion());
                break;
            }
        }
        if (!existe) {
            System.out.println("Esta persona no extste");
        }
    }
}
    

