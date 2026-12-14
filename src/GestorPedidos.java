import java.util.Locale;

public class GestorPedidos {

    private final CanalNotificacion canal;

    public GestorPedidos(CanalNotificacion canal) {
        this.canal = canal;
    }

    public String confirmar(String codigoPedido, MetodoEnvio envio, double pesoKg) {
        double tarifa = envio.calcularTarifa(pesoKg);
        String notificacion = canal.notificar("Pedido " + codigoPedido + " (" + envio.getNombre() + ")");
        return "Pedido " + codigoPedido + " | $" + String.format(Locale.US, "%.2f", tarifa) + " | " + notificacion;
    }
}
