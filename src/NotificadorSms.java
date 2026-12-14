public class NotificadorSms implements CanalNotificacion, EnviadorSms {

    @Override
    public String enviarSms(String numero, String texto) {
        return "SMS enviado a [" + numero + "]: " + texto;
    }

    @Override
    public String notificar(String mensaje) {
        return enviarSms("099000111", mensaje);
    }
}