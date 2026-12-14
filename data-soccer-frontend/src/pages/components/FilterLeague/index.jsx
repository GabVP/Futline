import { useEffect, useState } from 'react';
import { FilterContainer, ContainerHeader } from './style';
import { useMediaQuery } from '../../../hooks/useMediaQuery';
import { Modal } from '../../../components/Modal';

// O componente agora recebe props para ser dinâmico
export const FilterLeague = ({ label, modalCodes, years, selectedYear, onYearChange }) => {
	const [filterIsResponsive, setFilterIsResponsive] = useState(true);
	const isResponsive = useMediaQuery('(min-width: 480px)');

	useEffect(() => {
		isResponsive ? setFilterIsResponsive(true) : setFilterIsResponsive(false);
	}, [isResponsive]);

	return (
		<FilterContainer responsive={filterIsResponsive.toString()}>
			<div className="container-context">
				<ContainerHeader>
					<h1>{label}</h1>
					<Modal codes={modalCodes} />
				</ContainerHeader>

				{/* O select agora é dinâmico e controlado pelos props */}
				<select value={selectedYear} onChange={onYearChange}>
					{years && years.length > 0 ? (
						years.map(yearData => (
							<option key={yearData.id} value={yearData.ano}>
                Campeonato Brasileiro de {yearData.ano}
							</option>
						))
					) : (
						<option>Carregando temporadas...</option>
					)}
				</select>
			</div>

			<div className="container-league-logo">
				<img src="/images/logoLiga.png" alt="Logo da liga" />
			</div>
		</FilterContainer>
	);
};
