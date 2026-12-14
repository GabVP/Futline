import { API_URL } from '../../../../api';
import { useState, useEffect } from 'react';
import { GraphicContainer } from './styles.js';
import {
	BarChart, Bar, XAxis, YAxis,
	CartesianGrid, Tooltip, Legend, ResponsiveContainer
} from 'recharts';

const CustomTooltip = ({ active, payload, label }) => {
	if (active && payload && payload.length) {
		return (
			<div className="custom-tooltip">
				<p className="label">{`${label} : ${payload[0].value} gols`}</p>
			</div>
		);
	}
	return null;
};

export function CustomContentOfTooltip({ selectedYear }) {
	const [dataChart, setDataChart] = useState([]);

	useEffect(() => {
		if (selectedYear) {
			setDataChart([]);

			fetch(`${API_URL}/estatisticas/gols-por-posicao/ano/${selectedYear}`)
				.then(response => response.json())
				.then(data => {
					// ▼▼▼ CORREÇÃO APLICADA AQUI ▼▼▼
					// Filtramos a resposta para remover posições nulas OU com o nome "zagueira"
					const filteredData = data.filter(item => item.posicao && item.posicao.toLowerCase() !== 'zagueira');

					const formattedData = filteredData.map(item => ({
						position: item.posicao,
						gols: item.gols,
					}));
					setDataChart(formattedData);
				})
				.catch(error => console.error('Erro ao buscar estatísticas de gols por posição:', error));
		}
	}, [selectedYear]);

	return (
		<GraphicContainer>
			<div className="title">
				<h2>Total de Gols por Posição</h2>
			</div>
			<ResponsiveContainer width="100%" height={280} minWidth={0}>
				<BarChart data={dataChart} margin={{ top: 8, right: 10, bottom: 4 }}>
					<CartesianGrid strokeDasharray="3 3" />
					<XAxis dataKey="position" interval={0} tick={{ fontSize: 10 }} />
					<YAxis width={36} tick={{ fontSize: 11 }} />
					<Tooltip content={<CustomTooltip />} />
					<Legend />
					<Bar dataKey="gols" maxBarSize={40} fill="#06aa48" name="Gols na Temporada"/>
				</BarChart>
			</ResponsiveContainer>
		</GraphicContainer>
	);
}
