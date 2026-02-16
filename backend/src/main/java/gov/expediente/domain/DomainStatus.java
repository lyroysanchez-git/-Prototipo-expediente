package gov.expediente.domain;

public record DomainStatus(
        String id,
        String titulo,
        String estado,
        String color,
        String resumen,
        String mensajeParaUsted,
        String ultimaActualizacion
) {
}
