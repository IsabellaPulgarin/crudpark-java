package util;

import model.Ticket;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TicketPrinter {

    private static final String PRINTER_PATH = "/dev/usb/lp1";

    public TicketPrinter() {
        File printer = new File(PRINTER_PATH);
        if (printer.exists()) {
            System.out.println("✅ Impresora detectada en " + PRINTER_PATH);
        } else {
            System.out.println("⚠️ No se encontró la impresora en " + PRINTER_PATH);
        }
    }

    public static void printTurn(Ticket ticket) {

        try (OutputStream printer = new FileOutputStream(PRINTER_PATH)) {
            // Comandos ESC/POS
            byte[] init = {0x1B, 0x40};            // Inicializa
            byte[] center = {0x1B, 0x61, 0x01};    // Centrar
            byte[] left = {0x1B, 0x61, 0x00};      // Alinear a la izquierda
            byte[] sizeNormal = {0x1D, 0x21, 0x00}; // Tamaño normal
            byte[] sizeLarge = {0x1D, 0x21, 0x11};  // Doble ancho y alto
            byte[] sizeMedium = {0x1D, 0x21, 0x01}; // Solo doble alto
            byte[] cut = {0x1D, 0x56, 0x00};        // Cortar papel

            // 🔹 Inicializa impresora
            printer.write(init);
            // 🔹 Centrar texto
            printer.write(center);

            // 🔹 Texto normal
            /*
            printer.write(sizeNormal);
            String text = "\nSalud Linux!\n";
            printer.write(text.getBytes(StandardCharsets.US_ASCII));
            */


            // 🔹 Texto grande para el turno
            printer.write(sizeLarge);

            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            String fechaIngreso = ticket.getFechaHoraIngreso().format(fmt);



            String turnoTexto = "\n===============\n CrudPark \n===============\n" +
                    "Ticket: # "+ticket.getId() + "\n"
                    ;
            printer.write(turnoTexto.getBytes(StandardCharsets.US_ASCII));



            // 🔹 Tamaño medio para la fecha
            printer.write(sizeMedium);

            String fechaTexto = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) + "\n\n\n";


            String turno = "\nPlaca: " + ticket.getPlaca() +
                    "\nTipo: "+ticket.getTipoVehiculo() +
                    "\nIngreso: " +fechaIngreso +
                    "\nOperador: " +ticket.getNameOperadorIngreso() +
                    "\n\nGracias por su visita"+
                    "\n\n"+fechaTexto;

            printer.write(turno.getBytes("ISO-8859-1"));

            // 🔹 Restaurar tamaño normal y alineación a la izquierda
            printer.write(sizeNormal);
            printer.write(left);

            // 🔹 Cortar papel
            printer.write(cut);

            printer.flush();
            System.out.println("🖨️ Turno " + ticket.getId() + " impreso correctamente");

        } catch (Exception ex) {
            System.out.println("⚠️ Error al imprimir: " + ex.getMessage());
        }
    }

}
