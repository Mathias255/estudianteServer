package modelos;

/*
 * Autores: Dilan Salazar, Alexis González
 * Fecha: 27/11/2025
 * Descripción: Clase modelo que representa a un estudiante con sus datos
 * personales y sus notas.
 */

public class Estudiantes {

    // -----------------------------
    //      ATRIBUTOS / CAMPOS
    // -----------------------------

    /** Identificador único del estudiante */
    private Long idEstudiante;

    /** Nombre del estudiante */
    private String nombre;

    /** Apellido del estudiante */
    private String apellido;

    /** Correo electrónico del estudiante */
    private String correo;

    /** Dirección de residencia */
    private String direccion;

    /** Teléfono de contacto */
    private String telefono;

    /** Objeto que contiene las notas del estudiante */
    private Notas notas;


    /** Constructor vacío requerido por frameworks y serialización */
    public Estudiantes() {
    }

    /**
     * Constructor que permite inicializar un estudiante con sus datos básicos.
     *
     * @param idEstudiante Identificador del estudiante
     * @param nombre       Nombre del estudiante
     * @param apellido     Apellido del estudiante
     * @param correo       Correo electrónico
     * @param direccion    Dirección del estudiante
     * @param telefono     Teléfono de contacto
     */
    public Estudiantes(Long idEstudiante, String nombre, String apellido,
                       String correo, String direccion, String telefono) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.direccion = direccion;
        this.telefono = telefono;
    }


    public Long getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getNombre() {
        return nombre;
    }

    /** Establece el nombre del estudiante */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    /** Establece el apellido del estudiante */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    /** Establece el correo electrónico del estudiante */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    /** Establece la dirección de residencia */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    /** Establece el número telefónico del estudiante */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Notas getNotas() {
        return notas;
    }

    /** Asigna el objeto que contiene las notas del estudiante */
    public void setNotas(Notas notas) {
        this.notas = notas;
    }
}
