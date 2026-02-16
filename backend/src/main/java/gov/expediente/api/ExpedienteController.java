package gov.expediente.api;

import gov.expediente.domain.AuditEvent;
import gov.expediente.domain.CitizenOverview;
import gov.expediente.domain.DomainStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class ExpedienteController {

    @GetMapping("/overview")
    public CitizenOverview overview() {
        return new CitizenOverview(
                "María Fernanda López",
                "Está ingresando con su identidad oficial mediante Firma Digital.",
                "Con esta sesión usted autoriza la consulta interinstitucional de su expediente.",
                List.of(
                        new DomainStatus("identidad", "Identidad", "Al día", "verde", "Documento nacional vigente", "Su identidad oficial está validada.", "Hoy 08:31"),
                        new DomainStatus("trabajo", "Trabajo y Seguridad Social", "En proceso", "amarillo", "Aporte de enero en validación", "No requiere acción inmediata.", "Ayer 16:20"),
                        new DomainStatus("impuestos", "Impuestos y Obligaciones", "Pendiente", "rojo", "Declaración anual sin presentar", "Tiene 10 días para regularizar.", "12/03/2026"),
                        new DomainStatus("propiedades", "Propiedades", "Al día", "verde", "2 propiedades registradas", "No tiene observaciones vigentes.", "11/03/2026"),
                        new DomainStatus("vehiculos", "Vehículos", "Al día", "verde", "1 vehículo con revisión vigente", "Su estado vehicular está completo.", "10/03/2026"),
                        new DomainStatus("educacion", "Educación", "Al día", "verde", "Título técnico verificado", "Sus certificados están disponibles.", "09/03/2026"),
                        new DomainStatus("tramites", "Trámites en curso", "En proceso", "amarillo", "Renovación de licencia", "Le notificaremos el resultado oficialmente.", "Hoy 09:05"),
                        new DomainStatus("notificaciones", "Notificaciones oficiales", "Pendiente", "rojo", "2 comunicaciones sin abrir", "Revise sus notificaciones para evitar vencimientos.", "Hoy 07:55")
                ),
                List.of(
                        new AuditEvent("12/03/2026 08:31", "Consulta realizada con su autorización", "Sesión iniciada con Firma Digital"),
                        new AuditEvent("11/03/2026 17:40", "Descarga de certificado de domicilio", "Documento firmado digitalmente"),
                        new AuditEvent("10/03/2026 09:15", "Consulta de estado de aportes", "Acceso consentido por sesión autenticada")
                )
        );
    }
}
