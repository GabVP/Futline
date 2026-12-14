import { API_URL } from '../../api';
import { useEffect, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { ContentContainer } from '../components/ContentContainer';
import { PageContainer, TeamContainerHeader, PlayersList } from './styles';
import { FilterLeague } from '../components/FilterLeague';
import { Player } from './components/Player';
import { Footer } from '../components/Footer';
import { Button } from '../../components/Button';
import { CaretLeft } from 'phosphor-react';

export const Players = () => {
	const { teamID, teamName } = useParams();

	const [playersStats, setPlayersStats] = useState([]);
	const [isLoading, setIsLoading] = useState(true);
	const [availableYears, setAvailableYears] = useState([]);
	const [selectedYear, setSelectedYear] = useState('');

	useEffect(() => {
		fetch(`${API_URL}/campeonatos`)
			.then(res => res.json())
			.then(data => {
				setAvailableYears(data);
				if (data && data.length > 0) {
					setSelectedYear(data[0].ano);
				}
			});
	}, []);

	useEffect(() => {
		if (teamID && selectedYear) {
			setIsLoading(true);
			fetch(`${API_URL}/jogadores/time/${teamID}/ano/${selectedYear}`)
				.then(response => response.json())
				.then(data => {
					setPlayersStats(data);
					setIsLoading(false);
				})
				.catch(error => {
					console.error('Erro ao buscar jogadores:', error);
					setIsLoading(false);
				});
		}
	}, [teamID, selectedYear]);

	const handleYearChange = (event) => {
		setSelectedYear(event.target.value);
	};

	const query = [{
		label: 'Endpoint para buscar estatísticas de jogadores por time e ano.',
		code: '// GET /api/jogadores/time/{timeId}/ano/{ano}'
	}];

	return (
		<ContentContainer>
			<PageContainer>
				<FilterLeague
					label="Jogadores"
					modalCodes={query}
					years={availableYears}
					selectedYear={selectedYear}
					onYearChange={handleYearChange}
				/>
				<div>
					<TeamContainerHeader>
						<Link to='/times'>
							<Button variantType='icon' variantColor='gray-600' title='Voltar para times'>
								<CaretLeft weight='bold'/>
							</Button>
						</Link>
						<h3>{teamName.replace(/_/g, ' ')} - {selectedYear}</h3>
					</TeamContainerHeader>

					<PlayersList >
						{isLoading ? <p>Carregando...</p> :
							playersStats.map((stats) => {
								// ▼▼▼ VERIFICAÇÃO DE SEGURANÇA ▼▼▼
								if (!stats || !stats.jogador) {
									return null; // Ignora itens com dados inválidos para não quebrar a página
								}

								const playerData = {
									nome: stats.jogador.nome,
									posicao: stats.jogador.posicao,
									numero: stats.jogador.numero,
									gols: stats.gols,
									assistencias: stats.assistencias,
									cartoes_amarelos: stats.cartoes_amarelos,
									cartoes_vermelhos: stats.cartoes_vermelhos,
								};
								return <Player key={stats.jogador.id} playerData={playerData} />;
							})}
					</PlayersList>
				</div>
				<Footer />
			</PageContainer>
		</ContentContainer>
	);
};
