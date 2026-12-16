package cl.fatstoregym.fatstoregym.model;

public enum Estado {
    ACTIVA("Activa"),
    SUSPENDIDA("Suspendida"),
    FINALIZADA("Finalizada");

    private final String etiqueta;

    Estado(String etiqueta){
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString(){
        return etiqueta;
    }
}
