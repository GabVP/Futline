import { useEffect, useState } from 'react';
import {
	RoundContainer,
	MatchesList,
	MatchContainer,
	RoundHeader,
	TeamInfo, // Renamed from TeamContainer
	TeamName,
	ScoreBoardWrap,
	ScoreBoard,
	Crest,
} from './styles';
import { Button } from '../../../../components/Button';
import { CaretDown, CaretUp } from 'phosphor-react';


export const Round = ({ roundNumber, matchesData, index }) => {
	const [matchesListCollapse, setMatchesListCollapse] = useState(true);


	const handleMatchesListCollapse = () => {
		setMatchesListCollapse((prevState) => !prevState);
	};


	useEffect(() => {
		setMatchesListCollapse(index === 0);
	}, [index, roundNumber]);


	return (
		<RoundContainer>
			<RoundHeader isCollapsed={matchesListCollapse} onClick={handleMatchesListCollapse}>
				<h3>Rodada {roundNumber}</h3>
				<Button
					variantType='icon'
					variantColor='gray-600'
					title={matchesListCollapse ? 'Ocultar partidas' : 'Exibir partidas'}
				>
					{matchesListCollapse ? <CaretUp weight='bold' /> : <CaretDown weight='bold' />}
				</Button>
			</RoundHeader>
			<MatchesList isCollapsed={matchesListCollapse}>
				{matchesData && matchesData.map((partida) => {
					const {
						id,
						time_mandante,
						time_visitante,
						gols_mandante,
						gols_visitante,
						estadio
					} = partida;


					return (
						<MatchContainer key={id}>
							<TeamInfo align="start">
								<Crest team={time_mandante} />
								<TeamName>{time_mandante.nome}</TeamName>
							</TeamInfo>


							<ScoreBoardWrap>
								<ScoreBoard>
									{gols_mandante}
									<span>x</span>
									{gols_visitante}
								</ScoreBoard>
								<span>{estadio.nome}</span>
							</ScoreBoardWrap>


							<TeamInfo align="end">
								<TeamName>{time_visitante.nome}</TeamName>
								<Crest team={time_visitante} />
							</TeamInfo>
						</MatchContainer>
					);
				})}
			</MatchesList>
		</RoundContainer>
	);
};
