public class NotificadorEmail implements CanalNotificacion, EnviadorCorreo {

    @Override
    public String enviarCorreo(String asunto, String cuerpo) {
        return "Correo enviado [" + asunto + "]: " + cuerpo;
    }

    @Override
    public String notificar(String mensaje) {
        return enviarCorreo("Confirmacion", mensaje);
    }
}