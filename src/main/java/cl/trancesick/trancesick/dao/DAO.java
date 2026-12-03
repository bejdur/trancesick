package cl.trancesick.trancesick.dao;

import cl.trancesick.trancesick.model.ArticuloMusical;
import cl.trancesick.trancesick.model.Proveedor;

import java.util.List;

public interface DAO {

    List<ArticuloMusical> getArticuloMusical() throws PersistenciaException;

    void insertar(ArticuloMusical articuloMusical) throws PersistenciaException;

    void actualizar(ArticuloMusical articuloMusical) throws PersistenciaException;

    void eliminar(String codigo) throws PersistenciaException;

    List<Proveedor> obtenerProveedores() throws PersistenciaException;

    void insertar(Proveedor proveedor) throws PersistenciaException;

    void actualizar(Proveedor proveedor) throws PersistenciaException;

    void eliminarProveedor(String rut) throws PersistenciaException;
}