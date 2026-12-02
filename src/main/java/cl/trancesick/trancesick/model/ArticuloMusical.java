package cl.trancesick.trancesick.model;

public abstract class ArticuloMusical implements IEmbalable {
    private final String codigo;
    private String titulo;
    private String artista;
    private int anioLanzamiento;
    private String estado;
    private Proveedor proveedor;

    public ArticuloMusical(String codigo, String titulo, String artista,
                           int anioLanzamiento, Proveedor proveedor) {
        this.estado = "En catálogo";
        this.codigo = validarCodigo(codigo);
        setTitulo(titulo);
        setArtista(artista);
        setAnioLanzamiento(anioLanzamiento);
        setProveedor(proveedor);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo==null || titulo.isBlank()){
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        if (artista == null || artista.isBlank()) {
            throw new IllegalArgumentException("El artista no puede estar vacío");
        }
        this.artista = artista;
    }

    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {

        if (anioLanzamiento < 1950 ||anioLanzamiento > 2026) {
            throw new IllegalArgumentException("El año de lanzamiento debe estar entre 1950 y 2026");
        }
        this.anioLanzamiento = anioLanzamiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {

        if (!("En catálogo".equals(estado) || "Reservado".equals(estado) ||
                "Pagado".equals(estado) || "Entregado".equals(estado))) {
            throw new IllegalArgumentException("El estado ingresado no es válido");
        }
        this.estado = estado;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        if (proveedor == null) {
            throw new IllegalArgumentException("El proveedor no puede ser nulo");
        }
        this.proveedor = proveedor;
    }

    private String validarCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }
        return codigo;
    }
    protected static String validarCodigoCV(String codigo) {
        if (codigo == null || !codigo.matches("[A-Z]{3}[0-9]{4}|[A-Z]{2}[0-9]{5}")) {
            throw new IllegalArgumentException("El código debe tener 3 letras y 4 dígitos o 2 letras y 5 dígitos");
        }
        return codigo;
    }


    public abstract int calcularPrecio();
}
