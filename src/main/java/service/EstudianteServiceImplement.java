package service;

/*
 * Autores: Dilan Salazar, Alexis González
 * Fecha: 27/11/2025
 * Descripción: Implementación del servicio web para gestionar estudiantes
 * y calcular sus notas. Este servicio funciona completamente en memoria
 * utilizando listas estáticas para simular almacenamiento.
 */

import modelos.Estudiantes;
import modelos.Notas;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Implementación del servicio web definido en la interfaz Estudianteservice.
 * La anotación WebService la expone como un servicio SOAP.
 */
@WebService(endpointInterface = "service.Estudianteservice")
public class EstudianteServiceImplement implements Estudianteservice {


    /** Lista que almacena todos los estudiantes registrados */
    private static final List<Estudiantes> estudiantes = new ArrayList<>();

    /** Lista que almacena las notas registradas para estudiantes */
    private static final List<Notas> notasList = new ArrayList<>();

    /** Generador automático de IDs para estudiantes */
    private static final AtomicLong idGenerador = new AtomicLong();


    /**
     * Retorna la lista completa de estudiantes almacenados.
     *
     * @return Lista de estudiantes
     */
    @WebMethod
    @Override
    public List<Estudiantes> listar() {
        return estudiantes;
    }

    /**
     * Registra un nuevo estudiante asignándole un ID automáticamente.
     *
     * @param estudiante Datos del estudiante a registrar
     * @return El estudiante registrado con el ID asignado
     */
    @WebMethod
    @Override
    public Estudiantes estudiante(Estudiantes estudiante) {
        estudiante.setIdEstudiante(idGenerador.incrementAndGet());
        estudiantes.add(estudiante);
        return estudiante;
    }

    /**
     * Calcula las notas de un estudiante, determina su promedio y estado,
     * y guarda este resultado en memoria.
     *
     * @return Objeto Notas con promedio, estado y detalle de calificaciones
     */
    @WebMethod
    @Override
    public Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen) {

        // Buscar estudiante correspondiente al ID
        Estudiantes estudianteEncontrado = estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(idEstudiante))
                .findFirst()
                .orElse(null);

        if (estudianteEncontrado == null) {
            return null; // No existe el estudiante → no se calculan notas
        }

        //calcular promedio de notas
        double promedio = n1 * 0.22 + n2 * 0.22 + n3 * 0.22 + examen * 0.34;
        String estado;
        if (promedio >= 7.0) {
            estado = "Aprobado flaco, divertíte";
        }else if (promedio > 3.6 && promedio <= 6.99) {
            estado = "Y, ponele voluntad papá";
        }else {
            estado = "XD, te quedaste pa";
        }

        // Crear y rellenar objeto de notas
        Notas notas = new Notas();
        notas.setIdEstudiante(idEstudiante);
        notas.setNota1(n1);
        notas.setNota2(n2);
        notas.setNota3(n3);
        notas.setExamen(examen);
        notas.setPromedio(promedio);
        notas.setEstado(estado);

        // Guardar notas en la lista
        notasList.add(notas);

        // Asociar notas al estudiante
        estudianteEncontrado.setNotas(notas);

        return notas;
    }

    /**
     * Busca un estudiante según su ID.
     *
     * @param id ID del estudiante
     * @return Estudiante encontrado o null si no existe
     */
    @WebMethod
    @Override
    public Estudiantes buscarPorId(Long id) {
        return estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Obtiene las notas asociadas a un estudiante específico.
     *
     * @param idEstudiante ID del estudiante
     * @return Objeto Notas o null si no existen
     */
    @WebMethod
    @Override
    public Notas obtenerNotas(Long idEstudiante) {
        return notasList.stream()
                .filter(n -> n.getIdEstudiante().equals(idEstudiante))
                .findFirst()
                .orElse(null);
    }
}
