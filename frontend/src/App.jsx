import { useEffect, useState } from 'react';
import StatusCard from './components/StatusCard';
import AuditTimeline from './components/AuditTimeline';

const initialData = {
  ciudadano: 'Ciudadano/a',
  mensajeSesion: 'Validando firma digital...',
  consentimiento: 'Esta sesión permitirá consultar sus datos con su autorización legal.',
  dominios: [],
  auditoria: []
};

export default function App() {
  const [data, setData] = useState(initialData);

  useEffect(() => {
    fetch('http://localhost:8080/api/overview')
      .then((response) => response.json())
      .then(setData)
      .catch(() => {
        // Prototipo sin backend disponible: se mantiene estado inicial amigable.
      });
  }, []);

  return (
    <main className="layout">
      <header className="hero">
        <p className="eyebrow">Expediente Digital Ciudadano</p>
        <h1>Hola, {data.ciudadano}</h1>
        <p className="session-msg">{data.mensajeSesion}</p>
        <p className="consent-msg">{data.consentimiento}</p>
        <button className="primary-action">Ver detalle de identidad</button>
      </header>

      <section>
        <h2>Panorama general</h2>
        <div className="card-grid">
          {data.dominios.map((dominio) => (
            <StatusCard key={dominio.id} domain={dominio} />
          ))}
        </div>
      </section>

      <section>
        <h2>Trazabilidad y auditoría</h2>
        <AuditTimeline events={data.auditoria} />
      </section>
    </main>
  );
}
