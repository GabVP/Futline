// Preserve a grafia dos arquivos no Linux, mesmo quando o campeonato usa caixa alta.
const clubs = [
	'America-MG', 'America-RN', 'Athletico-PR', 'Atletico-GO', 'Atletico-MG', 'Avai',
	'Bahia', 'Barueri', 'Botafogo', 'Bragantino', 'Brasiliense', 'Ceara', 'Chapecoense',
	'Corinthians', 'Coritiba', 'Criciuma', 'Cruzeiro', 'CSA', 'Cuiaba', 'Figueirense',
	'Flamengo', 'Fluminense', 'Fortaleza', 'Goias', 'Gremio', 'Guarani', 'Internacional',
	'Ipatinga', 'Joinville', 'Juventude', 'Nautico', 'Palmeiras', 'Parana', 'Paysandu',
	'Ponte-Preta', 'Portuguesa', 'Santa-Cruz', 'Santo-Andre', 'Santos', 'Sao-Caetano',
	'Sao-Paulo', 'Sport', 'Vasco', 'Vitoria'
];

const crests = new Map(clubs.map(club => [club.toLowerCase(), `${club}.png`]));
crests.set('gremio-prudente', 'Gremio-Prudente.jpg');
crests.set('atletico-pr', 'Athletico-PR.png');
crests.set('ceara-sc', 'Ceara.png');
crests.set('ec-vitoria', 'Vitoria.png');
crests.set('sport-recife', 'Sport.png');
crests.set('vasco-da-gama', 'Vasco.png');

export function crestFile(name) {
	const key = name.trim().toLowerCase().normalize('NFD')
		.replace(/[\u0300-\u036f]/g, '').replace(/\s+/g, '-');
	return crests.get(key);
}
