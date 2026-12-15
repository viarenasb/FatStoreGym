package cl.fatstoregym.fatstoregym.model;

public enum Estado {
    ACTIVA("Activa"),
    SUSPENDIDA("Suspendida"),
    FINALIZADA("Finalizada");

    private final String ETIQUETA;

    Estado(String etiqueta){
        this.ETIQUETA = etiqueta;
    }

    @Override
    public String toString(){
        return ETIQUETA;
    }
}
