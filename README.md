# Prototipo: Expediente Digital Ciudadano

Prototipo UI/UX y arquitectura base para una plataforma estatal con identidad única del ciudadano.

## Principios implementados

- **Acceso exclusivo por Firma Digital** (sin usuario/contraseña, OTP ni redes sociales).
- **Consentimiento explícito y trazabilidad** en cada consulta interinstitucional.
- **Navegación por dominios de vida** del ciudadano, no por institución.
- **Diseño por tarjetas** con estados semánticos y lenguaje ciudadano.
- **Jerarquía progresiva:** entender → explorar → profundizar.

## Estructura

```text
backend/   # Spring Boot API (mock de integración interinstitucional)
frontend/  # React (dashboard ciudadano y componentes reutilizables)
```

## Backend (Spring Boot)

### Endpoints

- `GET /api/overview`: retorna panorama del ciudadano con:
  - mensaje de identidad oficial por firma digital,
  - consentimiento de consulta,
  - dominios de vida con estado,
  - línea de auditoría legal.

### Ejecutar

```bash
cd backend
mvn spring-boot:run
```

## Frontend (React + Vite)

### Pantallas/prototipo

1. **Ingreso legal** con mensaje claro de identidad oficial.
2. **Dashboard** con tarjetas por dominio:
   - Identidad
   - Trabajo y Seguridad Social
   - Impuestos y Obligaciones
   - Propiedades
   - Vehículos
   - Educación
   - Trámites en curso
   - Notificaciones oficiales
3. **Trazabilidad** en línea de tiempo visible al ciudadano.

### Ejecutar

```bash
cd frontend
npm install
npm run dev
```

Abrir: `http://localhost:5173`

## Recomendaciones para siguiente iteración

- Integrar middleware real de firma digital y validación de certificado.
- Implementar expiración de sesión, revalidación para acciones sensibles y pantalla de renovación de firma.
- Agregar tablas simples por dominio (máx. 4-5 columnas) en vistas de detalle.
- Incorporar pruebas de accesibilidad (contraste, navegación por teclado, tamaño de fuente para adultos mayores).
