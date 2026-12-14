import { API_URL } from '../../api';
import { useEffect, useState } from 'react';
import { TeamCrest } from '../../components/TeamCrest';
import { FilterLeague } from '../components/FilterLeague';
import { ContentContainer } from '../components/ContentContainer';
import { Footer } from '../components/Footer';
import { RankingContainer, Club, RankingPageContainer } from './styles';

export const Ranking = () => {
	const [classification, setClassification] = useState([]);
	const [isLoading, setIsLoading] = useState(true);
	const [selectedYear, setSelectedYear] = useState('');
	const [availableYears, setAvailableYears] = useState([]);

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
			fetch(`${API_URL}/ranking/ano/${selectedYear}`)
				.then(response => response.json())
				.then(data => {
					setClassification(data);
					setIsLoading(false);
				})
				.catch(error => {
					console.error('Erro ao buscar o ranking:', error);
					setIsLoading(false);
				});
		}
	}, [selectedYear]);

	const handleYearChange = (event) => {
		setSelectedYear(event.target.value);
	};

	const fillTable = () => {
		if (isLoading) {
			return (
				<tr>
					<td colSpan="12" style={{ textAlign: 'center', padding: '1rem' }}>Carregando classificação...</td>
				</tr>
			);
		}
		if (!classification || classification.length === 0) {
			return (
				<tr>
					<td colSpan="12" style={{ textAlign: 'center', padding: '1rem' }}>Nenhum dado de classificação encontrado para esta temporada.</td>
				</tr>
			);
		}

		// ▼▼▼ LÓGICA DE CLASSIFICAÇÃO ADICIONADA AQUI ▼▼▼
		const totalTeams = classification.length;

		return classification.map(rankingItem => {
			const {
				posicao, time, pontos, jogos, vitorias, empates, derrotas,
				gols_pro: golsPro, gols_contra: golsContra, saldo_gols: saldoGols,
				cartoes_amarelos: cartoesAmarelos, cartoes_vermelhos: cartoesVermelhos
			} = rankingItem;

			// Define a zona de rebaixamento (últimos 4 times)
			const isRelegationZone = totalTeams > 0 && posicao > totalTeams - 4;

			return (
			// Passando a informação como uma prop para o componente de estilo
				<Club key={time.id} relegationZone={isRelegationZone}>
					<td className="position">{posicao}º</td>
					<td className="soccer-team">
						<div>
							<TeamCrest team={time} />
							<span>{time.nome}</span>
						</div>
					</td>
					<td className="points">{pontos}</td>
					<td>{jogos}</td>
					<td>{vitorias}</td>
					<td>{empates}</td>
					<td>{derrotas}</td>
					<td>{golsPro}</td>
					<td>{golsContra}</td>
					<td>{saldoGols}</td>
					<td>{cartoesAmarelos}</td>
					<td>{cartoesVermelhos}</td>
				</Club>
			);
		});
	};

	const query = [{
		label: 'Endpoint que calcula a tabela de classificação para um ano.',
		code: '// GET /api/ranking/ano/{ano}'
	}];

	return (
		<ContentContainer>
			<RankingPageContainer>
				<FilterLeague
					label="Classificação"
					modalCodes={query}
					years={availableYears}
					selectedYear={selectedYear}
					onYearChange={handleYearChange}
				/>
				<RankingContainer>
					<table>
						<thead>
							<tr>
								<th>Posição</th>
								<th className="soccer-team">Clube</th>
								<th title="Pontos">PTS</th>
								<th title="Jogos">J</th>
								<th title="Vitórias">V</th>
								<th title="Empates">E</th>
								<th title="Derrotas">D</th>
								<th title="Gols Pró">GP</th>
								<th title="Gols Contra">GC</th>
								<th title="Saldo de Gols">SG</th>
								<th title="Cartões Amarelos">CA</th>
								<th title="Cartões Vermelhos">CV</th>
							</tr>
						</thead>
						<tbody>
							{fillTable()}
						</tbody>
					</table>
				</RankingContainer>
				<Footer />
			</RankingPageContainer>
		</ContentContainer>
	);
};
