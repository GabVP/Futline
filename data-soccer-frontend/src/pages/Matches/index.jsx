import { API_URL } from '../../api';
import { ContentContainer } from '../components/ContentContainer';
import { MatchesContainer, PageContainer } from './styles';
import { FilterLeague } from '../components/FilterLeague';
import { Footer } from '../components/Footer';
import { Round } from './components/Round';
import { Input } from '../../components/Input';
import { useEffect, useState } from 'react';

export const Matches = () => {
	const [roundData, setRoundData] = useState([]);
	const [roundFilter, setRoundFilter] = useState('1');
	const [isLoading, setIsLoading] = useState(true);

	// Estados para gerenciar a seleção de temporada
	const [availableYears, setAvailableYears] = useState([]);
	const [selectedYear, setSelectedYear] = useState('');

	// 1. Efeito para buscar os anos disponíveis (roda uma vez)
	useEffect(() => {
		fetch(`${API_URL}/campeonatos`)
			.then(response => response.json())
			.then(data => {
				setAvailableYears(data);
				// Define o ano mais recente como o padrão
				if (data && data.length > 0) {
					setSelectedYear(data[0].ano);
				}
			})
			.catch(error => console.error('Erro ao buscar anos:', error));
	}, []);

	// 2. Efeito que busca as partidas quando o ano OU a rodada mudam
	useEffect(() => {
		// Só executa a busca se um ano e uma rodada estiverem selecionados
		if (selectedYear && roundFilter) {
			setIsLoading(true);
			fetch(`${API_URL}/partidas/ano/${selectedYear}/rodada/${roundFilter}`)
				.then((response) => response.json())
				.then((data) => {
					setRoundData(data);
				})
				.catch(error => {
					console.error('Erro ao buscar partidas:', error);
					setRoundData([]);
				})
				.finally(() => setIsLoading(false));
		}
	}, [roundFilter, selectedYear]); // Depende tanto do filtro da rodada quanto do ano selecionado

	const handleRoundFilterInput = (event) => {
		setRoundFilter(event.target.value);
	};

	const handleYearChange = (event) => {
		setSelectedYear(event.target.value);
	};

	const query = [{
		label: 'Endpoint para buscar partidas por ano e rodada.',
		code: '// GET /api/partidas/ano/{ano}/rodada/{rodada}'
	}];

	return (
		<ContentContainer>
			<PageContainer>
				<FilterLeague
					label="Partidas"
					modalCodes={query}
					years={availableYears}
					selectedYear={selectedYear}
					onYearChange={handleYearChange}
				/>
				<Input
					type='number'
					placeholder='00'
					label='Buscar rodada:'
					srLabel={false}
					min={1}
					max={38}
					onChange={handleRoundFilterInput}
					value={roundFilter}
				/>
				<MatchesContainer>
					{isLoading ? (
						<p>Carregando partidas...</p>
					) : roundData.length > 0 ? (
						<Round
							key={`${selectedYear}-${roundFilter}`}
							roundNumber={roundFilter}
							matchesData={roundData}
							index={0}
						/>
					) : (
						<p>Nenhuma partida encontrada para esta rodada.</p>
					)}
				</MatchesContainer>
				<Footer />
			</PageContainer>
		</ContentContainer>
	);
};
