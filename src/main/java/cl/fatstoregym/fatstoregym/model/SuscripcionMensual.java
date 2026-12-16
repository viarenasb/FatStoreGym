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
        setCantidadSesiones(cantidadSesiones);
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

    public static int calcularCosto(int sesiones, boolean conTrainer){
        return BASE + (sesiones * VALOR_SESION) + (conTrainer ? RECARGO_TRAINER : 0);
    }

    @Override
    protected int calcularCostoBase() {
        return calcularCosto(cantidadSesiones, false);
    }

    @Override
    public String getTipoSuscripcion() {
        return "Mensual";
    }
}
