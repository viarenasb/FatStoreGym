package cl.fatstoregym.fatstoregym.model;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Suscripcion implements Entrenable {
    protected static final int RECARGO_TRAINER = 30_000;

    private int codigo; // 000 - Es correlativo y se asigna automaticamente
    private Cliente cliente;
    private LocalDate fechaInicio;
    private LocalDate fechaTermino;
    private Estado estado = Estado.ACTIVA;
    private boolean asignaTrainer;

    public Suscripcion(Cliente cliente, LocalDate fechaInicio, LocalDate fechaTermino, boolean asignaTrainer) {
        setCliente(cliente);
        setFechas(fechaInicio, fechaTermino);
        this.asignaTrainer = asignaTrainer;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (this.codigo != 0) {
            throw new IllegalStateException("el codigo no se puede modificar.");
        }
        if(codigo < 1){
            throw new IllegalArgumentException("Codigo fuera de rango debe ser mayor a 0.");
        }
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public final void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe asociar un cliente.");
        }
        this.cliente = cliente;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaTermino() {
        return fechaTermino;
    }

    public void setFechas(LocalDate inicio, LocalDate termino) {
        if (inicio == null || termino == null) {
            throw new IllegalArgumentException("Las fechas no pueden estar vacias.");
        }

        if (termino.isBefore(inicio)) {
            throw new IllegalArgumentException("La de termino no puede ser anterior a la fecha de inicio.");
        }

        this.fechaInicio = inicio;
        this.fechaTermino = termino;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }
        this.estado = estado;
    }

    @Override
    public boolean isAsignaTrainer() {
        return asignaTrainer;
    }

    @Override
    public void setAsignaTrainer(boolean asignaTrainer) {
        this.asignaTrainer = asignaTrainer;
    }

    @Override
    public int calcularRecargoTrainer() {
        return asignaTrainer ? RECARGO_TRAINER : 0;
    }

    protected abstract int calcularCostoBase();

    public final int calcularCostoSuscripcion() {
        return calcularCostoBase() + calcularRecargoTrainer();
    }

    public abstract String getTipoSuscripcion();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Suscripcion)) return false;
        Suscripcion otra = (Suscripcion) o;
        return codigo != 0 && codigo == otra.codigo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

}
