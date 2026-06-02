package Servicio;

import java.time.Duration;
import java.time.LocalTime;

public class ValidadorHorario {

    public static boolean tieneAtraso(LocalTime horaIngreso) {
        return horaIngreso.isAfter(LocalTime.of(8, 30));
    }

    public static String calcularTiempoExtra(LocalTime horaSalida) {

        LocalTime salidaNormal = LocalTime.of(17, 0);

        if (!horaSalida.isAfter(salidaNormal)) {
            return "";
        }

        Duration duracion =
                Duration.between(salidaNormal, horaSalida);

        long horas = duracion.toHours();
        long minutos = duracion.toMinutes() % 60;

        return "[TIEMPO EXTRA: " + horas + "h "
                + minutos + "m]";
    }
}