public class Socio {

    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private int edad;

    public Socio(String nombre, String apellidos, String dni, int edad) {
        this(nombre, apellidos, dni, "", "", edad);
    }

    public Socio(String nombre, String apellidos, String dni, String telefono, String email, int edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public int getEdad() {
        return edad;
    }

    // devuelve el maximo
    public int max() {
        if (edad < 14) {
            return 2;
        } else {
            return 5;
        }
    }
}
