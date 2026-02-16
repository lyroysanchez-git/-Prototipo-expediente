const colorClassByState = {
  verde: 'state-green',
  amarillo: 'state-yellow',
  rojo: 'state-red'
};

export default function StatusCard({ domain }) {
  const stateClass = colorClassByState[domain.color] || 'state-yellow';

  return (
    <article className="status-card">
      <header>
        <h3>{domain.titulo}</h3>
        <span className={`badge ${stateClass}`}>{domain.estado}</span>
      </header>
      <p>{domain.resumen}</p>
      <p className="meaning">¿Qué significa esto para usted? {domain.mensajeParaUsted}</p>
      <footer>
        <small>Actualizado: {domain.ultimaActualizacion}</small>
        <button className="link-action">Ver detalle</button>
      </footer>
    </article>
  );
}
