package gov.expediente.domain;

public record AuditEvent(
        String fecha,
        String evento,
        String fundamentoLegal
) {
}
