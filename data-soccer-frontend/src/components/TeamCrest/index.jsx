import { imagesPath } from '../../contexts/EnviromentContext';
import { crestFile } from './crests';

export function TeamCrest({ team, className }) {
	const file = crestFile(team.nome);
	const src = file ? `${imagesPath}/escudos/${file}` : team.escudo_url;
	if (!src) return null;

	// Esses dois PNGs têm grandes margens transparentes nas laterais.
	const objectFit = file === 'Bragantino.png' || file === 'Cuiaba.png' ? 'cover' : 'contain';
	return <img className={className} src={src} alt={`Escudo do ${team.nome}`} style={{ objectFit }} />;
}
