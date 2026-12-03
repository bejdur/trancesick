package cl.trancesick.trancesick.dao;

import cl.trancesick.trancesick.connection.ConexionDB;
import cl.trancesick.trancesick.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOImp implements DAO {

    @Override
    public List<ArticuloMusical> getArticuloMusical() throws PersistenciaException {
        String sql = "SELECT * FROM articulo_musical";
        List<ArticuloMusical> articulos = new ArrayList<>();
        List<Proveedor> proveedores = obtenerProveedores();
        ArticuloMusical articuloMusical;
        try (Connection cnx = ConexionDB.obtenerConexion();
             Statement stm = cnx.createStatement();
             ResultSet result = stm.executeQuery(sql)) {
            while (result.next()) {
                Proveedor proveedor = null;
                for (Proveedor p : proveedores) {
                    if (p.getRut().equals(result.getString("rut_proveedor"))) {
                        proveedor = p;
                        break;
                    }
                }
                if (proveedor == null) {
                    throw new PersistenciaException("Proveedor no encontrado");
                }
                if (result.getInt("id_tipo") == 1) { //CD
                    articuloMusical = new CD(result.getString("codigo"), result.getString("titulo"),
                            result.getString("artista"), result.getInt("anio_lanzamiento"),
                            proveedor, result.getInt("cantidad_discos"),
                            result.getString("tipo_edicion"));
                } else if (result.getInt("id_tipo") == 2) { //Vinilo
                    articuloMusical = new Vinilo(result.getString("codigo"), result.getString("titulo"),
                            result.getString("artista"), result.getInt("anio_lanzamiento"),
                            proveedor, result.getInt("tamanio_pulgadas"),
                            result.getInt("velocidad_rpm"));
                } else if (result.getInt("id_tipo") == 3) { //Casete
                    articuloMusical = new Casete(result.getString("codigo"), result.getString("titulo"),
                            result.getString("artista"), result.getInt("anio_lanzamiento"),
                            proveedor, result.getInt("duracion_minutos"),
                            result.getString("tipo_cinta"));
                } else {
                    throw new PersistenciaException("Tipo de artículo no válido");
                }
                articuloMusical.setEstado(result.getString("estado"));
                articulos.add(articuloMusical);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudieron obtener los artículos: " + e.getMessage());
        }
        return articulos;
    }


    @Override
    public void insertar(ArticuloMusical articuloMusical) throws PersistenciaException {
        String sql = "INSERT INTO articulo_musical (codigo, titulo, artista, anio_lanzamiento, estado, " +
                "rut_proveedor, id_tipo, cantidad_discos, tipo_edicion, tamanio_pulgadas, " +
                "velocidad_rpm, duracion_minutos, tipo_cinta) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cnx = ConexionDB.obtenerConexion();
             PreparedStatement stm = cnx.prepareStatement(sql)) {
            stm.setString(1, articuloMusical.getCodigo());
            stm.setString(2, articuloMusical.getTitulo());
            stm.setString(3, articuloMusical.getArtista());
            stm.setInt(4, articuloMusical.getAnioLanzamiento());
            stm.setString(5, articuloMusical.getEstado());
            stm.setString(6, articuloMusical.getProveedor().getRut());
            stm.setNull(8, Types.INTEGER);
            stm.setNull(9, Types.VARCHAR);
            stm.setNull(10, Types.INTEGER);
            stm.setNull(11, Types.INTEGER);
            stm.setNull(12, Types.INTEGER);
            stm.setNull(13, Types.VARCHAR);

            if (articuloMusical instanceof CD) {
                CD cd = (CD) articuloMusical;
                stm.setInt(7, 1);
                stm.setInt(8, cd.getCantidadDiscos());
                stm.setString(9, cd.getTipoEdicion());
            } else if (articuloMusical instanceof Vinilo) {
                Vinilo vinilo = (Vinilo) articuloMusical;
                stm.setInt(7, 2);
                stm.setInt(10, vinilo.getTamanioPulgadas());
                stm.setInt(11, vinilo.getVelocidadRPM());
            } else if (articuloMusical instanceof Casete) {
                Casete casete = (Casete) articuloMusical;
                stm.setInt(7, 3);
                stm.setInt(12, casete.getDuracionMinutos());
                stm.setString(13, casete.getTipoCinta());
            } else {
                throw new PersistenciaException("Tipo de artículo no válido");
            }
            int filasAfectadas = stm.executeUpdate();
            if (filasAfectadas != 1) {
                throw new PersistenciaException("No se pudo insertar el artículo");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo insertar el artículo: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(ArticuloMusical articuloMusical) throws PersistenciaException {
        String sql = "UPDATE articulo_musical SET titulo = ?, artista = ?, anio_lanzamiento = ?, estado = ?, " +
                "rut_proveedor = ?, cantidad_discos = ?, tipo_edicion = ?, tamanio_pulgadas = ?, " +
                "velocidad_rpm = ?, duracion_minutos = ?, tipo_cinta = ? WHERE codigo = ?";
        try (Connection cnx = ConexionDB.obtenerConexion();
             PreparedStatement stm = cnx.prepareStatement(sql)) {
            stm.setString(1, articuloMusical.getTitulo());
            stm.setString(2, articuloMusical.getArtista());
            stm.setInt(3, articuloMusical.getAnioLanzamiento());
            stm.setString(4, articuloMusical.getEstado());
            stm.setString(5, articuloMusical.getProveedor().getRut());
            stm.setNull(6, Types.INTEGER);
            stm.setNull(7, Types.VARCHAR);
            stm.setNull(8, Types.INTEGER);
            stm.setNull(9, Types.INTEGER);
            stm.setNull(10, Types.INTEGER);
            stm.setNull(11, Types.VARCHAR);

            if (articuloMusical instanceof CD) {
                CD cd = (CD) articuloMusical;
                stm.setInt(6, cd.getCantidadDiscos());
                stm.setString(7, cd.getTipoEdicion());
            } else if (articuloMusical instanceof Vinilo) {
                Vinilo vinilo = (Vinilo) articuloMusical;
                stm.setInt(8, vinilo.getTamanioPulgadas());
                stm.setInt(9, vinilo.getVelocidadRPM());
            } else if (articuloMusical instanceof Casete) {
                Casete casete = (Casete) articuloMusical;
                stm.setInt(10, casete.getDuracionMinutos());
                stm.setString(11, casete.getTipoCinta());
            } else {
                throw new PersistenciaException("Tipo de artículo no válido");
            }
            stm.setString(12, articuloMusical.getCodigo());
            int filasAfectadas = stm.executeUpdate();
            if (filasAfectadas != 1) {
                throw new PersistenciaException("No se pudo actualizar el artículo");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar el artículo: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM articulo_musical WHERE codigo = ?";
        try (Connection cnx = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = cnx.prepareStatement(sql)) {
            sentencia.setString(1, codigo);
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas != 1) {
                throw new PersistenciaException("No se pudo eliminar el artículo");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo eliminar el artículo: " + e.getMessage());
        }
    }

    //DAO Proveedor
    @Override
    public List<Proveedor> obtenerProveedores() throws PersistenciaException {
        String sql = "SELECT * FROM proveedor";
        List<Proveedor> proveedores = new ArrayList<>();
        Proveedor proveedor;
        try (Connection cnx = ConexionDB.obtenerConexion();
             Statement stm = cnx.createStatement();
             ResultSet result = stm.executeQuery(sql)) {
            while (result.next()) {
                proveedor = new Proveedor(result.getString("telefono"),
                        result.getString("razon_social"), result.getString("rut"));
                proveedores.add(proveedor);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudieron mostrar los proveedores: " + e.getMessage());
        }
        return proveedores;
    }


    @Override
    public void insertar(Proveedor proveedor) throws PersistenciaException {
        String sql = "INSERT INTO proveedor (rut, razon_social, telefono) VALUES (?, ?, ?)";
        try (Connection cnx = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = cnx.prepareStatement(sql)) {
            sentencia.setString(1, proveedor.getRut());
            sentencia.setString(2, proveedor.getRazonSocial());
            sentencia.setString(3, proveedor.getTelefono());
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas != 1) {
                throw new PersistenciaException("No se pudo insertar el proveedor");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo insertar el proveedor: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Proveedor proveedor) throws PersistenciaException {
        String sql = "UPDATE proveedor SET razon_social = ?, telefono = ? WHERE rut = ?";
        try (Connection cnx = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = cnx.prepareStatement(sql)) {
            sentencia.setString(1, proveedor.getRazonSocial());
            sentencia.setString(2, proveedor.getTelefono());
            sentencia.setString(3, proveedor.getRut());
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas != 1) {
                throw new PersistenciaException("No se pudo actualizar el proveedor");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar el proveedor: " + e.getMessage());
        }
    }

    @Override
    public void eliminarProveedor(String rut) throws PersistenciaException {
        String sql = "DELETE FROM proveedor WHERE rut = ?";
        try (Connection cnx = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = cnx.prepareStatement(sql)) {
            sentencia.setString(1, rut);
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas != 1) {
                throw new PersistenciaException("No se pudo eliminar el proveedor");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo eliminar el proveedor: " + e.getMessage());
        }
    }
}