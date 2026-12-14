import { API_URL } from '../../api';
import { useEffect, useState } from 'react';
import { ContentContainer } from '../components/ContentContainer';
import { StatisticsContainer } from './styles';
import { FilterLeague } from '../components/FilterLeague';
import { CustomContentOfTooltip } from './Components/CustomContentOfTooltip';
import { RadarChartComponent } from './Components/RadarChartComponent';
import { Footer } from '../components/Footer';

export const Statistics = () => {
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

	const handleYearChange = (event) => {
		setSelectedYear(event.target.value);
	};

	const query = [{ label: 'Estatísticas da temporada', code: '// GET /api/estatisticas/...' }];

	return (
		<ContentContainer>
			<StatisticsContainer>
				<FilterLeague
					label="Estatísticas"
					modalCodes={query}
					years={availableYears}
					selectedYear={selectedYear}
					onYearChange={handleYearChange}
				/>
				<CustomContentOfTooltip selectedYear={selectedYear} />
				<RadarChartComponent selectedYear={selectedYear} />
				<Footer />
			</StatisticsContainer>
		</ContentContainer>
	);
};
