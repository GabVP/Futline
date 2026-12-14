import { API_URL } from '../../../../api';
import { useState, useEffect } from 'react';
import { GraphicContainer } from './styles.js';
import {
	Radar, RadarChart, PolarGrid, PolarAngleAxis, PolarRadiusAxis, Legend,
	LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer
} from 'recharts';

export const RadarChartComponent = ({ selectedYear }) => {
	const [dataGolsEvolucao, setDataGolsEvolucao] = useState([]);
	const [dataChartComparation, setDataChartComparation] = useState(null);

	useEffect(() => {
		if (selectedYear) {
			setDataGolsEvolucao([]);
			setDataChartComparation(null);

			fetch(`${API_URL}/estatisticas/evolucao-gols/ano/${selectedYear}`)
				.then(response => response.json())
				.then(data => setDataGolsEvolucao(data));

			fetch(`${API_URL}/estatisticas/mandante-visitante/ano/${selectedYear}`)
				.then(response => response.json())
				.then(data => setDataChartComparation(data));
		}
	}, [selectedYear]);

	const fillChartComparation = () => {
		if (!dataChartComparation) return [];

		// ▼▼▼ ALTERAÇÃO APLICADA AQUI ▼▼▼
		// Removemos os objetos de Cartão Amarelo e Vermelho da lista
		return [
			{ subject: 'Vitórias', mandante: dataChartComparation.vitorias_mandante, visitante: dataChartComparation.vitorias_visitante },
			{ subject: 'Derrotas', mandante: dataChartComparation.derrotas_mandante, visitante: dataChartComparation.derrotas_visitante },
			{ subject: 'Empates', mandante: dataChartComparation.empates, visitante: dataChartComparation.empates },
		];
	};

	return (
		<GraphicContainer>
			<div className="graphic-responsive">
				<div className="chart">
					<div className="title"><h2>Evolução de Gols: Mandante X Visitante</h2></div>
					<ResponsiveContainer width="100%" height={300} minWidth={0}>
						<LineChart data={dataGolsEvolucao} margin={{ top: 8, right: 16, bottom: 4 }}>
							<CartesianGrid strokeDasharray="3 3" />
							<XAxis dataKey="rodada" interval="preserveStartEnd" minTickGap={10} tick={{ fontSize: 11 }} />
							<YAxis width={32} tick={{ fontSize: 11 }} />
							<Tooltip labelFormatter={round => `Rodada ${round}`} />
							<Legend />
							<Line type="monotone" dataKey="gols_mandante" name="Gols Mandante" stroke="#1581ed" dot={{ r: 2 }} />
							<Line type="monotone" dataKey="gols_visitante" name="Gols Visitante" stroke="#993399" dot={{ r: 2 }} />
						</LineChart>
					</ResponsiveContainer>
				</div>
				<div className="chart">
					<div className="title"><h2>Comparativo: Mandante X Visitante</h2></div>
					<ResponsiveContainer width="100%" height={300} minWidth={0}>
						<RadarChart outerRadius="66%" data={fillChartComparation()}>
							<PolarGrid />
							<PolarAngleAxis dataKey="subject" tick={{ fontSize: 12 }} />
							<PolarRadiusAxis domain={[0, 'auto']} tick={{ fontSize: 10 }} />
							<Radar name="Mandante" dataKey="mandante" stroke="#1581ed" fill="#1581ed" fillOpacity={0.6} />
							<Radar name="Visitante" dataKey="visitante" stroke="#993399" fill="#993399" fillOpacity={0.6} />
							<Legend />
						</RadarChart>
					</ResponsiveContainer>
				</div>
			</div>
		</GraphicContainer>
	);
};
