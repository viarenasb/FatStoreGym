package cl.fatstoregym.fatstoregym.model;

import java.time.LocalDate;

public class SuscripcionMensual extends Suscripcion {
    private static final int BASE = 20_000;
    private static final int VALOR_SESION = 2_500;
    private static final int MIN_SESIONES = 1;
    private static final int MAX_SESIONES = 30;

    private int cantidadSesiones;

    public SuscripcionMensual(Cliente cliente, LocalDate fechaInicio, LocalDate fechaTermino, boolean asignaTrainer, int cantidadSesiones) {
        super(cliente, fechaInicio, fechaTermino, asignaTrainer);
        this.cantidadSesiones = cantidadSesiones;
    }

    public int getCantidadSesiones(){
        return cantidadSesiones;
    }

    public final void setCantidadSesiones(int cantidadSesiones){
        if(cantidadSesiones < MIN_SESIONES || cantidadSesiones > MAX_SESIONES){
            throw new IllegalArgumentException("Las sesiones deben estar entre " + MIN_SESIONES + " y " + MAX_SESIONES + ".");
        }
        this.cantidadSesiones = cantidadSesiones;
    }

    @Override
    protected int calcularCostoBase() {
        return BASE + cantidadSesiones * VALOR_SESION;
    }

    @Override
    public String getTipoSuscripcion() {
        return "Mensual";
    }
}
