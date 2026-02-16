export default function AuditTimeline({ events }) {
  if (!events.length) {
    return <p className="empty">No hay eventos para mostrar aún.</p>;
  }

  return (
    <ol className="timeline">
      {events.map((event, index) => (
        <li key={index}>
          <strong>{event.evento}</strong>
          <p>{event.fecha}</p>
          <p>{event.fundamentoLegal}</p>
        </li>
      ))}
    </ol>
  );
}
