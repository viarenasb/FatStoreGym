package cl.fatstoregym.fatstoregym.dao;

import cl.fatstoregym.fatstoregym.conexion.ConexionDB;
import cl.fatstoregym.fatstoregym.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FatStoreGymMysqlDAO implements FatStoreGymDAO{

    private static final int ID_TIPO_MENSUAL = 1;
    private static final int ID_TIPO_ANUAL = 2;

    private static final String INSERTAR = """
            INSERT INTO suscripcion (RUN_CLI, DV_CLI, NOMBRE_CLI, APPATERNO_CLI, APMATERNO_CLI, TELEFONO,
                                     CORREO, FECHA_INICIO, FECHA_TERMINO, ID_TIPO_SUS, ASIGNA_TRAINER,
                                     VALOR_SUS, ESTADO, CANTIDAD_SESIONES, ACCESO_SPA)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private static final String ELIMINAR = "DELETE FROM suscripcion WHERE ID_SUSCRIPCION = ?";

    private static final String LISTAR = "SELECT * FROM suscripcion ORDER BY ID_SUSCRIPCION";

    @Override
    public List<Suscripcion> obtenerSuscripciones() {
        String accion = "obtener las suscripciones.";
        List<Suscripcion> resultado = new ArrayList<>();

        try (Connection conexion = ConexionDB.obtener();
             Statement sentencia = conexion.createStatement();
             ResultSet rs = sentencia.executeQuery(LISTAR)) {

            while (rs.next()) {
                resultado.add(cargarDatos(rs));
            }
            return resultado;

        } catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException("No se pudo " + accion, e);
        }
    }

    @Override
    public boolean guardar(Suscripcion suscripcion) {

        String accion = "registrar la suscripcion.";
        if (suscripcion == null || suscripcion.getCodigo() != 0) {
            throw new PersistenciaException("No se pudo " + accion);
        }

        try (Connection conexion = ConexionDB.obtener();
             PreparedStatement sentencia = conexion.prepareStatement(INSERTAR, Statement.RETURN_GENERATED_KEYS)) {

            asignarDatos(sentencia, suscripcion);

            if (sentencia.executeUpdate() == 0) {
                return false;
            }

            try (ResultSet codigo = sentencia.getGeneratedKeys()) {
                if (codigo.next()) {
                    suscripcion.setCodigo(codigo.getInt(1));
                }
            }
            return true;

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo " + accion, e);
        }
    }

    @Override
    public boolean eliminar(Suscripcion suscripcion) {
        String accion = "eliminar la suscripcion.";
        if (suscripcion == null || suscripcion.getCodigo() == 0) {
            throw new PersistenciaException("No se pudo " + accion);
        }

        try (Connection conexion = ConexionDB.obtener();
             PreparedStatement sentencia = conexion.prepareStatement(ELIMINAR)) {

            sentencia.setInt(1, suscripcion.getCodigo());
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo " + accion, e);
        }
    }

    //Metodos auxiliares
    private static void asignarDatos(PreparedStatement sentencia, Suscripcion suscripcion) throws SQLException {
        Cliente cliente = suscripcion.getCliente();
        String[] runPartes = cliente.getRun().split("-"); //Separa el digito verificador del rut

        sentencia.setString(1, runPartes[0]); //Asigna el rut sin DV
        sentencia.setString(2, runPartes[1]); //Asigna el DV
        sentencia.setString(3, cliente.getNombre());
        sentencia.setString(4, cliente.getApellidoPaterno());

        if (cliente.getApellidoMaterno() != null) {
            sentencia.setString(5, cliente.getApellidoMaterno());
        } else {
            sentencia.setNull(5, Types.VARCHAR);
        }

        if (cliente.getTelefono() != null) {
            sentencia.setInt(6, Integer.parseInt(cliente.getTelefono()));
        } else {
            sentencia.setNull(6, Types.INTEGER);
        }

        sentencia.setString(7, cliente.getCorreo());
        sentencia.setDate(8, Date.valueOf(suscripcion.getFechaInicio()));
        sentencia.setDate(9, Date.valueOf(suscripcion.getFechaTermino()));
        sentencia.setBoolean(11, suscripcion.isAsignaTrainer());
        sentencia.setInt(12, suscripcion.calcularCostoSuscripcion());
        sentencia.setString(13, suscripcion.getEstado().name());

        if (suscripcion instanceof SuscripcionMensual mensual) {
            sentencia.setInt(10, ID_TIPO_MENSUAL);
            sentencia.setInt(14, mensual.getCantidadSesiones());
            sentencia.setNull(15, Types.BOOLEAN);
        } else if (suscripcion instanceof SuscripcionAnual anual) {
            sentencia.setInt(10, ID_TIPO_ANUAL);
            sentencia.setNull(14, Types.INTEGER);
            sentencia.setBoolean(15, anual.isAccesoZonaSpa());
        } else {
            throw new SQLException("Tipo de suscripción no admitido.");
        }
    }

    private static Suscripcion cargarDatos(ResultSet rs) throws SQLException {
        String run = rs.getString("RUN_CLI") + "-" + rs.getString("DV_CLI");

        int tel = rs.getInt("TELEFONO");
        String telefono = rs.wasNull() ? null : String.valueOf(tel);

        Cliente cliente = new Cliente(run,
                rs.getString("NOMBRE_CLI"),
                rs.getString("APPATERNO_CLI"),
                rs.getString("APMATERNO_CLI"),
                telefono,
                rs.getString("CORREO"));

        LocalDate inicio = rs.getDate("FECHA_INICIO").toLocalDate();
        LocalDate termino = rs.getDate("FECHA_TERMINO").toLocalDate();
        boolean trainer = rs.getBoolean("ASIGNA_TRAINER");

        Suscripcion suscripcion;
        if (rs.getInt("ID_TIPO_SUS") == ID_TIPO_MENSUAL) {
            suscripcion = new SuscripcionMensual(cliente, inicio, termino, trainer, rs.getInt("CANTIDAD_SESIONES"));
        } else {
            suscripcion = new SuscripcionAnual(cliente, inicio, termino, trainer, rs.getBoolean("ACCESO_SPA"));
        }

        suscripcion.setCodigo(rs.getInt("ID_SUSCRIPCION"));
        suscripcion.setEstado(Estado.valueOf(rs.getString("ESTADO")));
        return suscripcion;
    }
}
