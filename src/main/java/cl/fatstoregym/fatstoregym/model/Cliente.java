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

        int guion = run.length() - 2;

        if((guion != 7 && guion != 8) || run.charAt(guion) != '-' || !soloDigitos(run.substring(0, guion)) || !(esDigito(run.charAt(guion + 1)) || run.charAt(guion + 1) == 'K')){
            throw new IllegalArgumentException("Format invalido. Use 12345678-5");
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

        telefono = telefono.trim().replace(" ", "").replace("-", "");

        if(telefono.length() != 9 || telefono.charAt(0) != '9' || !soloDigitos(telefono)){
            throw new IllegalArgumentException("El telefono debe tener 9 digitos y comenzar con 9");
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

        correo = correo.trim().toLowerCase();

        if(correo.length() > 100){
            throw new IllegalArgumentException("El correo no puede superar los 100 caracteres");
        }

        if(!correoValido(correo)){
            throw new IllegalArgumentException("El correo no tiene un formato valido (ej. nombre@dominio.cl)");
        }
        this.correo = correo;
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
        valor = valor.trim();

        if(valor.length() < 3 || valor.length() > 50){
            throw new IllegalArgumentException("El " + campo + " debe tener enter 3 y 50 caracteres");
        }

        for (char c : valor.toCharArray()){
            if(!Character.isLetter(c) && c != ' '){
                throw new IllegalArgumentException("El " + campo + " solo puede contener letras");
            }
        }
        return valor;
    }

    private boolean correoValido(String correo){
        int arroba = correo.indexOf('@');
        if(arroba < 1 || arroba != correo.lastIndexOf('@')) return false;

        String usuario = correo.substring(0, arroba);
        String dominio = correo.substring(arroba + 1);

        for(char c : usuario.toCharArray()){
            if(!esLetraSimple(c) && !esDigito(c) && "._%+-".indexOf(c) == -1) return false;
        }

        int punto = dominio.lastIndexOf('.');
        if(punto < 1 || dominio.startsWith(".") || dominio.contains("..")) return false;

        for(char c : dominio.toCharArray()){
            if(!esLetraSimple(c) && !esDigito(c) && c != '-' && c != '.') return false;
        }

        String extension = dominio.substring(punto + 1);
        if(extension.length() < 2) return false;

        for (char c : extension.toCharArray()){
            if(!esLetraSimple(c)) return false;
        }
        return true;
    }

    private boolean esDigito(char c){
        return c >= '0' && c <= '9';
    }

    private boolean esLetraSimple(char c){
        return (c >= 'a' && c <= 'z' || (c >= 'A' && c <= 'Z'));
    }

    private boolean soloDigitos(String texto){
        for (char c : texto.toCharArray()){
            if(!esDigito(c)) return false;
        }
        return true;
    }

    public int getNumeroRun(){
        return Integer.parseInt(run.substring(0, run.indexOf('-')));
    }

    public String getDv(){
        return run.substring(run.indexOf('-') + 1);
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
