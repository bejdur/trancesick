package cl.trancesick.trancesick.dao;

import cl.trancesick.trancesick.model.ArticuloMusical;


import java.sql.SQLException;
import java.util.List;

public interface DAO {

    List<ArticuloMusical> obtenerTodos() throws SQLException;

    List<ArticuloMusical> getArticuloMusical() throws PersistenciaException, SQLException;

    void insertar(ArticuloMusical articuloMusical) throws PersistenciaException;

    void actualizar(ArticuloMusical articuloMusical) throws PersistenciaException;

    void eliminar(int idArticuloMusical) throws PersistenciaException;
}
