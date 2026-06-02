package app;

import Modelo.Funcionario;
import Servicio.GestorArchivos;

import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestorArchivos gestor = new GestorArchivos();

        System.out.print("Rut: ");
        String rut = sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Hora (HH:mm): ");
        LocalTime hora = LocalTime.parse(sc.nextLine());

        System.out.println("1. Ingreso");
        System.out.println("2. Salida");
        System.out.print("Opción: ");

        int opcion = sc.nextInt();

        Funcionario funcionario = new Funcionario(rut, nombre, hora);

        if (opcion == 1) {
            gestor.registrarIngreso(funcionario);
        } else {
            gestor.registrarSalida(funcionario);
        }

        System.out.println("Registro guardado.");
    }
}