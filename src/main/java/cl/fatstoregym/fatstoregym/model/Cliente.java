package cl.fatstoregym.fatstoregym.model;

public class Cliente {
    private String run;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;     // nullable
    private String telefono;            // nullable
    private String correo;

    public Cliente(String run, String nombre, String apellidoPaterno, String apellidoMaterno, String telefono, String correo) {
        setRun(run);
        setNombre(nombre);
        setApellidoPaterno(apellidoPaterno);
        setApellidoMaterno(apellidoMaterno);
        setTelefono(telefono);
        setCorreo(correo);
    }

    public String getRun(){
        return run;
    }

    public void setRun(String run) {
        if(run == null || run.trim().isEmpty()){
            throw new IllegalArgumentException("El run no puede estar vacio");
        }

        run = run.trim().replace(".", "").toUpperCase();

        if(!run.matches("\\d{7,8}-[0-9K]")){
            throw new IllegalArgumentException("Formato invalido. Use 12345678-5");
        }

        String[] partes = run.split("-");

        if(!dvCorrecto(partes[0], partes[1].charAt(0))){
            throw new IllegalArgumentException("El digito verificador no corresponde");
        }

        this.run = run;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }

        this.nombre = validarTexto(nombre, "nombre");
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        if(apellidoPaterno == null || apellidoPaterno.trim().isEmpty()){
            throw new IllegalArgumentException("El apellido no puede estar vacio");
        }

        this.apellidoPaterno = validarTexto(apellidoPaterno, "apellido paterno");
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        if(apellidoMaterno == null || apellidoMaterno.trim().isEmpty()){
            this.apellidoMaterno = null; // Campo opcional
            return;
        }

        this.apellidoMaterno = validarTexto(apellidoMaterno, "apellido materno");
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if(telefono == null || telefono.trim().isEmpty()){
            this.telefono = null;
            return;
        }

        telefono = telefono.trim().replaceAll("[\\s\\-]", "");

        if(!telefono.matches("^9\\d{8}$")){
            throw new IllegalArgumentException("El telefono debe tener 9 digitos y comenzar con 9 (ej. 912345678)");
        }

        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if(correo == null || correo.trim().isEmpty()){
            throw new IllegalArgumentException("El correo no puede estar vacio");
        }

        if(correo.length() > 100){
            throw new IllegalArgumentException("El correo no puede superar los 100 caracteres");
        }

        if(!correo.matches("^[A-Za-z0-9._%+\\-]+@[A-Za-z0-9\\-]+(\\.[A-Za-z0-9\\-]+)*\\.[A-Za-z]{2,}$")){
            throw new IllegalArgumentException("El correo no tiene un formato valido (ej. nombre@dominio.cl)");
        }
        this.correo = correo.trim().toLowerCase();
    }

    // Validación run
    private boolean dvCorrecto(String cuerpo, char dv){
        int suma = 0;
        int factor = 2;

        for(int i = cuerpo.length() - 1; i >= 0; i--){
            suma += Character.getNumericValue(cuerpo.charAt(i)) * factor;
            factor = (factor == 7) ? 2 : factor + 1;
        }
        int resto = 11 - (suma % 11);
        char esperado = (resto == 11) ? '0' : (resto == 10) ? 'K' : (char) ('0' + resto);
        return esperado == dv;
    }

    // Validación texto
    private String validarTexto(String valor, String campo){
        valor = valor.trim().replaceAll("\\s+", " ");

        if(valor.length() < 3 || valor.length() > 50){
            throw new IllegalArgumentException("El " + campo + " debe tener enter 3 y 50 caracteres");
        }

        /*
         * Una o más letras, seguidas opcionalmente de grupos de "espacio + letras".
         * Acepta tildes, ñ, ü, pero rechaza numeros, simbolos y espacios dobles o al final
         * */
        if(!valor.matches("\\p{L}+( \\p{L}+)*")){
            throw new IllegalArgumentException("El " + campo + " solo puede contener letras");
        }
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente)) return false;
        return run.equals(((Cliente) o).run);
    }

    @Override
    public int hashCode() {
        return run.hashCode();
    }
}
