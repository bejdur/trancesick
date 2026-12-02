package cl.trancesick.trancesick.model;

public abstract class ArticuloMusical implements IEmbalable {
    private final String codigo;
    private String titulo;
    private String artista;
    private int anioLanzamiento;
    private String estado;
    private Proveedor proveedor;

    public ArticuloMusical(String codigo, String titulo, String artista,
                           int anioLanzamiento, String estado, Proveedor proveedor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.artista = artista;
        this.anioLanzamiento = anioLanzamiento;
        this.estado = "En catálogo";
        this.proveedor = proveedor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }


    public abstract int calcularPrecio();
}
