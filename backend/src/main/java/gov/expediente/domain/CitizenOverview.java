package gov.expediente.domain;

import java.util.List;

public record CitizenOverview(
        String ciudadano,
        String mensajeSesion,
        String consentimiento,
        List<DomainStatus> dominios,
        List<AuditEvent> auditoria
) {
}
