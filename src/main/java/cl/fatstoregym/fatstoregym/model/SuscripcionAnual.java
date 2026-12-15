package cl.fatstoregym.fatstoregym.model;

import java.time.LocalDate;

public class SuscripcionAnual extends Suscripcion{
    private static final int TARIFA_ANUAL = 180_000;
    private static final int RECARGO_SPA = 20_000;

    private boolean accesoZonaSpa;

    public SuscripcionAnual(Cliente cliente, LocalDate fechaInicio, LocalDate fechaTermino, boolean asignaTrainer, boolean accesoZonaSpa){
        super(cliente, fechaInicio, fechaTermino, asignaTrainer);
        this.accesoZonaSpa = accesoZonaSpa;
    }

    public boolean isAccesoZonaSpa(){
        return accesoZonaSpa;
    }

    public void setAccesoZonaSpa(boolean accesoZonaSpa){
        this.accesoZonaSpa = accesoZonaSpa;
    }

    @Override
    protected int calcularCostoBase(){
        return TARIFA_ANUAL + (accesoZonaSpa ? RECARGO_SPA : 0);
    }

    @Override
    public String getTipoSuscripcion(){
        return "Anual";
    }
}
