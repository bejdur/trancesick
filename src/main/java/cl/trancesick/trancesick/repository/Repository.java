package cl.trancesick.trancesick.repository;

import cl.trancesick.trancesick.dao.DAO;
import cl.trancesick.trancesick.dao.DAOImp;
import cl.trancesick.trancesick.dao.PersistenciaException;
import cl.trancesick.trancesick.model.ArticuloMusical;
import cl.trancesick.trancesick.model.Proveedor;

import java.util.List;

public class Repository {
    private final DAO dao = new DAOImp();
    private static final int LIMITE_PROVEEDOR = 10;

    public List<ArticuloMusical> obtenerArticulos() throws PersistenciaException {
        return dao.getArticuloMusical();
    }

    public List<Proveedor> obtenerProveedores() throws PersistenciaException {
        return dao.obtenerProveedores();
    }

    public void registrar(ArticuloMusical articulo, boolean nuevoProveedor) throws PersistenciaException {
        validarArticulo(articulo, false);
        if (nuevoProveedor) {
            dao.insertar(articulo.getProveedor());
        }
        dao.insertar(articulo);
    }

    public void actualizar(ArticuloMusical articulo, boolean nuevoProveedor) throws PersistenciaException {
        validarArticulo(articulo, true);
        if (nuevoProveedor) {
            dao.insertar(articulo.getProveedor());
        }
        dao.actualizar(articulo);
    }

    public void eliminar(String codigo) throws PersistenciaException {
        dao.eliminar(codigo);
    }

    private void validarArticulo(ArticuloMusical articulo, boolean enEdicion) throws PersistenciaException {
        int cantidad = 0;

        for (ArticuloMusical a : obtenerArticulos()) {
            if (a.getCodigo().equals(articulo.getCodigo())) {
                if (!enEdicion) {
                    throw new IllegalArgumentException("El código ya se encuentra registrado");
                }
                continue;
            }

            if (a.getProveedor().getRut().equals(articulo.getProveedor().getRut())) {
                cantidad++;
            }
        }

        if (cantidad >= LIMITE_PROVEEDOR) {
            throw new IllegalArgumentException("El proveedor alcanzó el límite de artículos");
        }
    }
}