public class Main {
    public static void main(String[] args) {
        MetodoEnvio terrestre = new EnvioTerrestre();
        MetodoEnvio retiro = new EnvioRetiroTienda();

        GestorPedidos gestorCorreo = new GestorPedidos(new NotificadorSms());
        GestorPedidos gestorSms = new GestorPedidos(new NotificadorSms());

        System.out.println(gestorCorreo.confirmar("PED-101", terrestre, 4.0));
        System.out.println(gestorSms.confirmar("PED-102", retiro, 4.0));
    }
}
