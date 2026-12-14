import { API_URL } from '../../api';
import { useState, useEffect } from 'react';
import { TeamCrest } from '../../components/TeamCrest';
import { Link } from 'react-router-dom';
import { ContentContainer } from '../components/ContentContainer';
import { TeamsContainer, Team } from './styles';
import { FilterLeague } from '../components/FilterLeague';
import { Input } from '../../components/Input';
import { Footer } from '../components/Footer';

export const Teams = () => {

	const [searchTeam, setSearchTeam] = useState('');
	const [teamsStats, setTeamsStats] = useState([]);
	const [isLoading, setIsLoading] = useState(true);

	const [availableYears, setAvailableYears] = useState([]);
	const [selectedYear, setSelectedYear] = useState('');

	useEffect(() => {
		fetch(`${API_URL}/campeonatos`)
			.then(response => response.json())
			.then(data => {
				setAvailableYears(data);
				if (data && data.length > 0) {
					setSelectedYear(data[0].ano);
				}
			})
			.catch(error => console.error('Erro ao buscar anos:', error));
	}, []);

	useEffect(() => {
		if (selectedYear) {
			setIsLoading(true);
			fetch(`${API_URL}/times-stats/ano/${selectedYear}`)
				.then(response => response.json())
				.then(data => {
					setTeamsStats(data);
					setIsLoading(false);
				})
				.catch(error => {
					console.error('Erro ao buscar estatísticas dos times:', error);
					setIsLoading(false);
				});
		}
	}, [selectedYear]);

	const handleYearChange = (event) => {
		setSelectedYear(event.target.value);
	};

	const fillTeams = () => {
		if (isLoading) {
			return <p>Carregando times...</p>;
		}

		const filteredTeams = teamsStats
			.filter(stats => stats.time.nome.toUpperCase().includes(searchTeam.toUpperCase()))
			.sort((a, b) => a.time.nome.localeCompare(b.time.nome));

		return filteredTeams.map((stats) => {
			// ▼▼▼ A CORREÇÃO ESTÁ AQUI ▼▼▼
			// Mapeamos os nomes em snake_case da API para as variáveis que o componente usa
			const {
				time, vitorias, empates, derrotas,
				gols_pro: golsPro,
				artilheiro_nome: artilheiroNome,
				artilheiro_gols: artilheiroGols
			} = stats;

			const teamNameForUrl = time.nome.replace(/ /g, '_');

			return (
				<Team key={time.id}>
					<div className="information">
						<h2>{time.nome}</h2>
						<div className="stats">
							<ul>
								<li>Vitórias: <span>{vitorias}</span></li>
								<li>Empates: <span>{empates}</span></li>
								<li>Derrotas: <span>{derrotas}</span></li>
								<li>Total de Gols: <span>{golsPro}</span></li>
							</ul>
							<ul>
								<li><strong>Artilheiro:</strong></li>
								<li style={{ whiteSpace: 'normal' }}>
									{artilheiroNome}
									<span> ({artilheiroGols} gols)</span>
								</li>
							</ul>
						</div>
					</div>
					<div className="cast">
						<TeamCrest team={time} />
						<Link to={`/times/${time.id}/${teamNameForUrl}/jogadores`}>
							<p>Ver Elenco</p>
						</Link>
					</div>
				</Team>
			);
		});
	};

	const query = [{
		label: 'Endpoint para buscar estatísticas dos times por ano.',
		code: '// GET /api/times-stats/ano/{ano}'
	}];

	return (
		<ContentContainer>
			<TeamsContainer>
				<FilterLeague
					label="Times"
					modalCodes={query}
					years={availableYears}
					selectedYear={selectedYear}
					onYearChange={handleYearChange}
				/>
				<Input
					label="Buscar Time:"
					type="text"
					placeholder="Nome do time"
					onChange={(event) => setSearchTeam(event.target.value)}
					value={searchTeam}
				/>
				<section className="teams-presentation">
					{fillTeams()}
				</section>
				<Footer />
			</TeamsContainer>
		</ContentContainer>
	);
};
