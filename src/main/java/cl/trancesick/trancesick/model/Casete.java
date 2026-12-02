package cl.trancesick.trancesick.model;

public class Casete extends ArticuloMusical{
    private int duracionMinutos;
    private String tipoCinta;

    public Casete(String codigo, String titulo, String artista, int anioLanzamiento,
                  Proveedor proveedor, int duracionMinutos, String tipoCinta) {

        super(validarCodigoCasete(codigo), titulo, artista, anioLanzamiento, proveedor);
        setDuracionMinutos(duracionMinutos);
        setTipoCinta(tipoCinta);
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos < 10 || duracionMinutos > 120) {
            throw new IllegalArgumentException("La duración debe estar entre 10 y 120 minutos");
        }
        this.duracionMinutos = duracionMinutos;
    }

    public String getTipoCinta() {
        return tipoCinta;
    }

    public void setTipoCinta(String tipoCinta) {
        if (!("Normal".equalsIgnoreCase(tipoCinta) || "Cromo".equalsIgnoreCase(tipoCinta)
                || "Metal".equalsIgnoreCase(tipoCinta))) {
            throw new IllegalArgumentException("El tipo de cinta debe ser Normal, Cromo o Metal");
        }
        this.tipoCinta = tipoCinta;
    }

    private static String validarCodigoCasete(String codigo) {
        if (codigo == null || !codigo.matches("[A-Z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("El código debe tener 3 letras y 3 dígitos");
        }
        return codigo;
    }

    @Override
    public int calcularPrecio() {
        int precio = 9000;

        for (int i = 0; i < duracionMinutos; i += 30) {
            precio += 1500;
        }
        return precio;
    }

    @Override
    public boolean requiereEmbalajeEspecial() {
        return false;
    }
}
