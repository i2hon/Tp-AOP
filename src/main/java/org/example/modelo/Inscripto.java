package org.example.modelo;


public class Inscripto {
    private String apellido;
    private String nombre;
    private int dni;
    private String telefono;
    private String email;
    private int idConcurso;

    public Inscripto(String apellido, String nombre, int dni, String telefono, String email, int idConcurso){
        validarNombre(nombre);
        validarApellido(apellido);
        validarDni(dni);
        validarEmail(email);
        validarTelefono(telefono);
        validarIdConcurso(idConcurso);
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.idConcurso = idConcurso;
    }

    private void validarNombre(String nombre){
        if(nombre==null || nombre.isEmpty()){
            throw new RuntimeException("el nombre del inscripto es invalido");
        }
    }

    private void validarApellido(String apellido){
        if(apellido==null || apellido.isEmpty()){
            throw new RuntimeException("el apellido del inscripto es invalido");
        }
    }
    private void validarEmail(String email){
        if(!checkEmail(email)){
            throw new RuntimeException("el email del inscripto es invalido");
        }
    }
    private boolean checkEmail(String email) {
        if (email == null) {
            return false;
        }
        String regex = "^[\\w-_\\.+]*[\\w-_\\.]\\@([\\w]+\\.)+[\\w]+[\\w]$";
        return email.matches(regex);
    }

    private void validarDni(int dni){
        if(dni<=0){
            throw new RuntimeException("el dni del inscripto es invalido");
        }
    }

    private void validarIdConcurso(int idConcurso) {
        if(idConcurso<=0){
            throw new RuntimeException("el id del concurso es invalido");
        }
    }

    private void validarTelefono(String telefono){
        if(!checkPhone(telefono)){
            throw new RuntimeException("el numero de telefono es invalido");
        }
    }
    private boolean checkPhone(String telefono) {
        if (telefono == null) {
            return false;
        }
        String regex = "\\d{4}-\\d{6}";
        return telefono.matches(regex);
    }

    public String apellidoInscripto(){
        return apellido;
    }

    public String nombreInscripto(){
        return nombre;
    }

    public int dni(){
        return dni;
    }

    public int idConcurso(){
        return idConcurso;
    }

    public String telefono(){
        return telefono;
    }

    public String email(){
        return email;
    }

}