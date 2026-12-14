

    public String enviarCorreo(String asunto, String cuerpo) {
        return "PENDIENTE_ISP";
    }

    public String notificar(String mensaje) {
        return enviarCorreo("Confirmacion", mensaje);
    }

    public static void main(String[] args) {
    }
