package service;

/*
 * Autores: Dilan Salazar, Alexis González
 * Fecha: 27/11/2025
 * Descripción: Interfaz del servicio web encargado de gestionar estudiantes
 * y calcular/obtener sus notas.
 */

import jakarta.jws.WebService;
import modelos.Estudiantes;
import modelos.Notas;

import java.util.List;

/**
 * Interfaz expuesta como servicio Web (SOAP) para la gestión de estudiantes.
 */
@WebService
public interface Estudianteservice {

    /**
     * Obtiene la lista completa de estudiantes registrados.
     *
     * @return Lista de objetos Estudiantes
     */
    List<Estudiantes> listar();

    /**
     * Guarda o actualiza los datos de un estudiante.
     *
     * @param estudiante Objeto Estudiantes con la información a registrar
     * @return El estudiante procesado (registrado o actualizado)
     */
    Estudiantes estudiante(Estudiantes estudiante);

    /**
     * Calcula las notas de un estudiante a partir de sus calificaciones.
     */
    Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen);

    /**
     * Busca un estudiante por su ID.
     *
     * @param id Identificador del estudiante
     * @return Objeto Estudiantes si existe, null en caso contrario
     */
    Estudiantes buscarPorId(Long id);

    /**
     * Obtiene las notas asociadas a un estudiante.
     *
     * @param idEstudiante Identificador del estudiante
     * @return Objeto Notas correspondiente al estudiante
     */
    Notas obtenerNotas(Long idEstudiante);
}
