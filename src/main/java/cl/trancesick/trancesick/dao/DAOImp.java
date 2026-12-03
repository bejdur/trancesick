package cl.trancesick.trancesick.dao;

import cl.trancesick.trancesick.connection.ConexionDB;
import cl.trancesick.trancesick.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public abstract class DAOImp implements DAO {

    @Override
    public List<ArticuloMusical> getArticuloMusical() throws PersistenciaException, SQLException {
        String sql = "SELECT * FROM articulo_musical;";
        String sql2 = "SELECT * FROM proveedor;";
        List<ArticuloMusical> articulos = new ArrayList<>();
        ArticuloMusical articuloMusical;
        try {
            Connection cnx = ConexionDB.obtenerConexion();
            Statement stm = cnx.createStatement();
            ResultSet result = stm.executeQuery(sql);
            Statement stm2 = cnx.createStatement();
            ResultSet result2 = stm2.executeQuery(sql2);
            while  (result.next()) {
                if (result.getInt("id_tipo") == 1) {//CD
                    articuloMusical = new CD(result.getString("codigo"),result.getString("titulo"),
                            result.getString("artista"),result.getInt("anio_lanzamiento"),
                            new Proveedor(result2.getString("rut"),result2.getString("razon_social"),result2.getString("telefono"))
                            ,result.getInt("cantidadDiscos"),
                            result.getString("tipo_edicion"));
                    articulos.add(articuloMusical);
                }
                if (result.getInt("id_tipo") == 2) {//Vinilo
                    articuloMusical = new Vinilo(result.getString("codigo"),result.getString("titulo"),
                            result.getString("artista"),result.getInt("anio_lanzamiento"),
                            new Proveedor(result2.getString("rut"),result2.getString("razon_social"),result2.getString("telefono")),
                            result.getInt("tamanio_pulgadas"),result.getInt("velocidad_rpm"));
                    articulos.add(articuloMusical);
                }
                if (result.getInt("id_tipo") == 3) {//Casette
                    articuloMusical = new Casete(result.getString("codigo"),result.getString("titulo"),
                            result.getString("artista"),result.getInt("anio_lanzamiento"),
                            new Proveedor(result2.getString("rut"),result2.getString("razon_social"),result2.getString("telefono")),
                            result.getInt("duracion_minutos"),result.getString("tipo_edicion"));
                    articulos.add(articuloMusical);
                }
            }
        }catch(SQLException e){
            throw new SQLException("No se pudo insertar el articulo");
        }
        return articulos; //agrega la lista con addAll a una observable list declarada en el controlador
    }


    @Override
    public void insertar(ArticuloMusical articuloMusical) throws PersistenciaException {
        try{
            Connection cnx = ConexionDB.obtenerConexion();
            if (articuloMusical instanceof Casete){
                String sql = "INSERT INTO articulo_musical (titulo, artista, anio_lanzamiento, estado, duracion_minutos, tipo_cinta) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement stm = cnx.prepareStatement(sql);
                stm.setString(1, articuloMusical.getTitulo());
                stm.setString(2, articuloMusical.getArtista());
                stm.setInt(3, articuloMusical.getAnioLanzamiento());
                stm.setString(4,articuloMusical.getEstado());
                stm.setInt(5,((Casete) articuloMusical).getDuracionMinutos());
                stm.setString(6,((Casete) articuloMusical).getTipoCinta());
                stm.executeUpdate();
            }
            if (articuloMusical instanceof CD){
                String sql = "INSERT INTO articulo_musical (titulo, artista, anio_lanzamiento, estado, cantidad_discos, tipo_edicion) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement stm = cnx.prepareStatement(sql);
                stm.setString(1, articuloMusical.getTitulo());
                stm.setString(2, articuloMusical.getArtista());
                stm.setInt(3, articuloMusical.getAnioLanzamiento());
                stm.setString(4,articuloMusical.getEstado());
                stm.setInt(5,((CD) articuloMusical).getCantidadDiscos());
                stm.setString(6,((CD) articuloMusical).getTipoEdicion());
                stm.executeUpdate();
            }
            if (articuloMusical instanceof Vinilo){
                String sql = "INSERT INTO articulo_musical (titulo, artista, anio_lanzamiento, estado, tamanio_pulgadas, velocidad_rpm) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement stm = cnx.prepareStatement(sql);
                stm.setString(1, articuloMusical.getTitulo());
                stm.setString(2, articuloMusical.getArtista());
                stm.setInt(3, articuloMusical.getAnioLanzamiento());
                stm.setString(4,articuloMusical.getEstado());
                stm.setInt(5, ((Vinilo) articuloMusical).getTamanioPulgadas());
                stm.setInt(6, ((Vinilo) articuloMusical).getVelocidadRPM());
                stm.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void actualizar(ArticuloMusical articuloMusical){
        String sql = "UPDATE articulo_musical SET titulo = ?, artista = ?, anio_lanzamiento = ?, estado = ?" +
                " cantidad_discos = ?, tipo_edicion = ?, tamanio_pulgadas = ?, velocidad_rpm = ?, duracion_minutos = ?, tipo_cinta = ?";
        try {
            Connection cnx = ConexionDB.obtenerConexion();
            if (articuloMusical instanceof Casete){
                PreparedStatement stm = cnx.prepareStatement(sql);
                stm.setString(1, articuloMusical.getTitulo());
                stm.setString(2, articuloMusical.getArtista());
                stm.setInt(3, articuloMusical.getAnioLanzamiento());
                stm.setString(4,articuloMusical.getEstado());
                stm.setInt(5,((Casete) articuloMusical).getDuracionMinutos());
                stm.setString(6,((Casete) articuloMusical).getTipoCinta());
                stm.executeUpdate();
            }

            if (articuloMusical instanceof CD){
                PreparedStatement stm = cnx.prepareStatement(sql);
                stm.setString(1, articuloMusical.getTitulo());
                stm.setString(2, articuloMusical.getArtista());
                stm.setInt(3, articuloMusical.getAnioLanzamiento());
                stm.setString(4,articuloMusical.getEstado());
                stm.setInt(5, ((CD) articuloMusical).getCantidadDiscos());
                stm.setString(6,((CD) articuloMusical).getTipoEdicion());
                stm.executeUpdate();
            }

            if (articuloMusical instanceof Vinilo){
                PreparedStatement stm = cnx.prepareStatement(sql);
                stm.setString(1, articuloMusical.getTitulo());
                stm.setString(2, articuloMusical.getArtista());
                stm.setInt(3, articuloMusical.getAnioLanzamiento());
                stm.setString(4,articuloMusical.getEstado());
                stm.setInt(5, ((Vinilo) articuloMusical).getTamanioPulgadas());
                stm.setInt(6, ((Vinilo) articuloMusical).getVelocidadRPM());
                stm.executeUpdate();
            }
        }catch(SQLException e) {
            throw new PersistenciaException(e.getMessage());
        }
    }

    @Override
    public void eliminar(int idArticuloMusical) throws PersistenciaException {
        String sql = "DELETE FROM articulo_musical WHERE id = ?";
        try (Connection cnx = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = cnx.prepareStatement(sql);){
            sentencia.setInt(1, idArticuloMusical);
            sentencia.executeUpdate();
        }catch (SQLException e) {
            throw new PersistenciaException(e.getMessage());
        }

    }

//DAO Proveedor
    public List<Proveedor> obtenerProveedores()throws PersistenciaException {
        String sql = "SELECT * FROM proveedor";
        List<Proveedor> proveedores = new ArrayList<>();
        Proveedor proveedor;
        try {
            Connection cnx = ConexionDB.obtenerConexion();
            Statement stm = cnx.createStatement();
            ResultSet result = stm.executeQuery(sql);
            while (result.next()) {
                proveedor = new Proveedor(result.getString("rut"), result.getString("razon_social"), result.getString("telefono"));
                proveedores.add(proveedor);
            }
        }catch (SQLException e) {
            throw new PersistenciaException("No se pudo mostrar los Proveedores");
        }
        return proveedores;
    }


    public void insertar(Proveedor proveedor) {
        String sql = "INSERT INTO proveedor (rut,razon_social,telefono) VALUES (?,?,?)";
        try {
            Connection cnx = ConexionDB.obtenerConexion();
            PreparedStatement sentencia = cnx.prepareStatement(sql);
            sentencia.setString(1, proveedor.getRut());
            sentencia.setString(2, proveedor.getRazonSocial());
            sentencia.setString(3, proveedor.getTelefono());
            sentencia.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo insertar el proveedor");
        }

    }

    public void actualizar(Proveedor proveedor) {
        String sql = "UPDATE proveedor SET rut = ?,razon_social = ?, telefono = ? WHERE id = ?";
        try {
            Connection cnx = ConexionDB.obtenerConexion();
            PreparedStatement sentencia = cnx.prepareStatement(sql);
            sentencia.setString(1, proveedor.getRut());
            sentencia.setString(2, proveedor.getRazonSocial());
            sentencia.setString(3, proveedor.getTelefono());
            sentencia.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar el proveedor");
        }

    }

    public void eliminar(String rut) throws PersistenciaException {
        String sql = "DELETE FROM articulo_musical WHERE id = ?";
        try (Connection cnx = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = cnx.prepareStatement(sql);){
            sentencia.setString(1, rut);
            sentencia.executeUpdate();
        }catch (SQLException e) {
            throw new PersistenciaException(e.getMessage());
        }

    }
}
