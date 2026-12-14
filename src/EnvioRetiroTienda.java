public class EnvioRetiroTienda implements MetodoEnvio {

    @Override
    public double calcularTarifa(double pesoKg) {
        return 0.0;
    }

    @Override
    public String getNombre() {
        return "Retiro en tienda";
    }
}