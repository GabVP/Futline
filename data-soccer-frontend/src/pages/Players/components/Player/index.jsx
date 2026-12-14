import { useContext } from 'react';
import { EnviromentContext } from '../../../../contexts/EnviromentContext';
import {
	PlayerContainer,
	PlayerName,
	ImageContainer,
	PlayerPlaceholder,
	CardsWrap,
	Card,
	PlayerDataList,
	PlayerData
} from './styles';

export const Player = ({ playerData }) => {
	const { imagesPath } = useContext(EnviromentContext);

	const {
		nome,
		posicao,
		numero,
		gols,
		cartoes_amarelos,
		cartoes_vermelhos,
	} = playerData;

	const getPlayerPortuguesePosition = (englishPosition) => {
		const positionsTranslations = {
			'midfielder': 'Meio-campo',
			'forward': 'Atacante',
			'defender': 'Defensor',
			'goalkeeper': 'Goleiro',
		};
		return positionsTranslations[String(englishPosition).toLowerCase()] || englishPosition;
	};

	return (
		<PlayerContainer>
			<PlayerName>
				{nome} {numero && `(${numero})`}
			</PlayerName>

			<ImageContainer>
				<PlayerPlaceholder>
					<img
						src={`${imagesPath}/player-placeholder.svg`}
						alt="Silhueta jogador"
					/>
				</PlayerPlaceholder>

				<CardsWrap>
					<Card>
						<img src={`${imagesPath}/yellow-card.svg`} alt="Cartão amarelo" />
						<span>{cartoes_amarelos}</span>
					</Card>
					<Card>
						<img src={`${imagesPath}/red-card.svg`} alt="Cartão vermelho" />
						<span>{cartoes_vermelhos}</span>
					</Card>
				</CardsWrap>
			</ImageContainer>

			<PlayerDataList>
				<PlayerData>
          Posição: <span>{getPlayerPortuguesePosition(posicao) || 'N/A'}</span>
				</PlayerData>
				<PlayerData>Gols na temporada: <span>{gols}</span></PlayerData>

				{/* A linha de Assistências foi removida daqui */}
			</PlayerDataList>
		</PlayerContainer>
	);
};
