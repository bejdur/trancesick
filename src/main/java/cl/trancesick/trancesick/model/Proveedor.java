package cl.trancesick.trancesick.model;

public class Proveedor {
    private String rut;
    private String razonSocial;
    private String telefono;

    public Proveedor(String telefono, String razonSocial, String rut) {
        setTelefono(telefono);
        setRut(rut);
        setRazonSocial(razonSocial);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío");
        }

        this.rut = rut;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        if (razonSocial == null || razonSocial.isBlank()) {
            throw new IllegalArgumentException("La razón social no puede estar vacía");
        }
        this.razonSocial = razonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("[0-9]{9}")) {
            throw new IllegalArgumentException("El teléfono debe contener 9 dígitos");
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return razonSocial;
    }
}
