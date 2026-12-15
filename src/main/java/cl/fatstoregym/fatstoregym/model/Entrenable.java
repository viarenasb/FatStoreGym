package cl.fatstoregym.fatstoregym.model;

public interface Entrenable {
    boolean isAsignaTrainer();

    void setAsignaTrainer(boolean asignaTrainer);

    int calcularRecargoTrainer();
}
