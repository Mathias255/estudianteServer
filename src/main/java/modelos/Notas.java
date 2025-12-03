package modelos;

/*
 * Autores: Dilan Salazar, Alexis González
 * Fecha: 27/11/2025
 * Descripción: Clase modelo que representa las calificaciones de un estudiante
 * incluyendo notas parciales, examen final, promedio y estado académico.
 */

public class Notas {

    /** Identificador del estudiante al que pertenecen las notas */
    private Long idEstudiante;

    /** Primera nota parcial */
    private double nota1;

    /** Segunda nota parcial */
    private double nota2;

    /** Tercera nota parcial */
    private double nota3;

    /** Nota del examen final */
    private double examen;

    /** Promedio calculado del estudiante */
    private double promedio;

    /** Estado del estudiante (Aprobado / Reprobado) */
    private String estado;


    /** Constructor vacío requerido por librerías y frameworks */
    public Notas() {
    }

    /**
     * Constructor que inicializa todas las notas del estudiante.
     *
     * @param idEstudiante Identificador del estudiante
     * @param nota1        Primera nota
     * @param nota2        Segunda nota
     * @param nota3        Tercera nota
     * @param examen       Nota del examen final
     * @param promedio     Promedio calculado
     * @param estado       Estado del estudiante (Aprobado/Reprobado)
     */
    public Notas(long idEstudiante, double nota1, double nota2, double nota3,
                 double examen, double promedio, String estado) {

        this.idEstudiante = idEstudiante;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.examen = examen;
        this.promedio = promedio;
        this.estado = estado;
    }


    public Long getIdEstudiante() {
        return idEstudiante;
    }

    /** Establece el ID del estudiante */
    public void setIdEstudiante(Long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public double getNota1() {
        return nota1;
    }

    /** Establece la primera nota parcial */
    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    /** Establece la segunda nota parcial */
    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota3() {
        return nota3;
    }

    /** Establece la tercera nota parcial */
    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }

    public double getExamen() {
        return examen;
    }

    /** Establece la nota del examen final */
    public void setExamen(double examen) {
        this.examen = examen;
    }

    public double getPromedio() {
        return promedio;
    }

    /** Establece el promedio final del estudiante */
    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public String getEstado() {
        return estado;
    }

    /** Establece el estado académico (Aprobado/Reprobado) */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
