import java.util.Locale;

public class GestorReservas {
    private final ValidadorReserva validador;
    private final ServicioNotificacion notificacion;

    public GestorReservas(ValidadorReserva validador, ServicioNotificacion notificacion) {
        this.validador = validador;
        this.notificacion = notificacion;
    }

    public String procesar(Reserva reserva) {
        String codigo = (reserva != null) ? reserva.getCodigo() : "SIN_CODIGO";

        if (!validador.esValida(reserva)) {
            return "Reserva invalida: " + codigo;
        }

        double total = reserva.getNoches() * reserva.getTarifaNoche();
        String mensaje = codigo + " - " + reserva.getHuesped() + " - Total: "
                + String.format(Locale.US, "%.2f", total);

        return notificacion.enviar(mensaje);
    }
}