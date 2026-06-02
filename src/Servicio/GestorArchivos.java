package Servicio;

import Modelo.Funcionario;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GestorArchivos {

    private static final String CARPETA = "archivos";

    public GestorArchivos() {

        File carpeta = new File(CARPETA);

        if (!carpeta.exists()) {
            carpeta.mkdir();
        }
    }

    private String generarNombreArchivo(String tipo) {

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd_MM_yyyy");

        return CARPETA + "/"
                + tipo
                + "_Empleados_Fecha_"
                + LocalDate.now().format(formato)
                + ".txt";
    }

    public void registrarIngreso(Funcionario funcionario) {

        String registro =
                "Rut: " + funcionario.getRut()
                        + " | Nombre: " + funcionario.getNombre()
                        + " | Hora de ingreso: "
                        + funcionario.getHora();

        if (ValidadorHorario.tieneAtraso(
                funcionario.getHora())) {

            registro += " [ATRASO]";
        }

        escribirArchivo(
                generarNombreArchivo("Ingreso"),
                registro);
    }

    public void registrarSalida(Funcionario funcionario) {

        String registro =
                "Rut: " + funcionario.getRut()
                        + " | Nombre: " + funcionario.getNombre()
                        + " | Hora de salida: "
                        + funcionario.getHora();

        String extra =
                ValidadorHorario.calcularTiempoExtra(
                        funcionario.getHora());

        if (!extra.isEmpty()) {
            registro += " " + extra;
        }

        escribirArchivo(
                generarNombreArchivo("Salida"),
                registro);
    }

    private void escribirArchivo(
            String archivo,
            String registro) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(
                                     archivo, true))) {

            bw.write(registro);
            bw.newLine();

        } catch (IOException e) {
            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
}