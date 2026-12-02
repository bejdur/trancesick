    package cl.trancesick.trancesick.model;

    public class CD extends ArticuloMusical{

        private int cantidadDiscos;
        private String tipoEdicion;

        public CD(String codigo, String titulo, String artista,
                  int anioLanzamiento, Proveedor proveedor,
                  int cantidadDiscos, String tipoEdicion) {

            super(validarCodigoCV(codigo), titulo, artista, anioLanzamiento, proveedor);
            setCantidadDiscos(cantidadDiscos);
            setTipoEdicion(tipoEdicion);
        }

        public int getCantidadDiscos() {
            return cantidadDiscos;
        }

        public void setCantidadDiscos(int cantidadDiscos) {

            if (cantidadDiscos < 1 || cantidadDiscos > 6) {
                throw new IllegalArgumentException("La cantidad de discos debe estar entre 1 y 6");
            }
            this.cantidadDiscos = cantidadDiscos;
        }

        public String getTipoEdicion() {
            return tipoEdicion;
        }

        public void setTipoEdicion(String tipoEdicion) {
            if (!("Estándar".equalsIgnoreCase(tipoEdicion) || "Deluxe".equalsIgnoreCase(tipoEdicion)
                    || "Remasterizada".equalsIgnoreCase(tipoEdicion))) {
                throw new IllegalArgumentException("El tipo de edición debe ser Estándar, Deluxe o Remasterizada");
            }
            this.tipoEdicion = tipoEdicion;
        }

        @Override
        public int calcularPrecio() {
            int precio= 12000;

            if(tipoEdicion.equalsIgnoreCase("Deluxe")){
                precio+=5000;
            } else if (tipoEdicion.equalsIgnoreCase("Remasterizada")) {
                precio+=3000;
            }

            return precio;
        }

        @Override
        public boolean requiereEmbalajeEspecial() {
            return cantidadDiscos>2;
        }
    }
