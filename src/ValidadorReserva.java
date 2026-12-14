public class ValidadorReserva {

    public boolean esValida(Reserva reserva) {
        if (reserva == null) {
            return false;
        }

        if (reserva.getHuesped() == null || reserva.getHuesped().trim().isEmpty()) {
            return false;
        }

        if (reserva.getNoches() <= 0 || reserva.getTarifaNoche() <= 0) {
            return false;
        }

        return true;
    }
}