package cl.trancesick.trancesick.model;

public class Vinilo extends ArticuloMusical{

    private int tamanioPulgadas;
    private int velocidadRPM;

    public Vinilo(String codigo, String titulo, String artista, int anioLanzamiento,
                  Proveedor proveedor, int tamanioPulgadas, int velocidadRPM) {
        super(validarCodigoCV(codigo), titulo, artista, anioLanzamiento, proveedor);
        setTamanioPulgadas(tamanioPulgadas);
        setVelocidadRPM(velocidadRPM);
    }

    public int getTamanioPulgadas() {
        return tamanioPulgadas;
    }

    public void setTamanioPulgadas(int tamanioPulgadas) {
        if (!(tamanioPulgadas == 7 || tamanioPulgadas == 10 || tamanioPulgadas == 12)) {

            throw new IllegalArgumentException("El tamaño debe ser de 7, 10 o 12 pulgadas");
        }
        this.tamanioPulgadas = tamanioPulgadas;
    }

    public int getVelocidadRPM() {
        return velocidadRPM;
    }

    public void setVelocidadRPM(int velocidadRPM) {
        if (!(velocidadRPM == 33 || velocidadRPM == 45 || velocidadRPM == 78)) {
            throw new IllegalArgumentException("La velocidad debe ser de 33, 45 o 78 RPM");
        }
        this.velocidadRPM = velocidadRPM;
    }

    @Override
    public int calcularPrecio() {
        int precio= 25000;

        if(tamanioPulgadas==12){
            precio+=8000;
        }

        return precio;
    }

    @Override
    public boolean requiereEmbalajeEspecial() {
        return true;
    }
}
