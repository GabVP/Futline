import assert from 'node:assert/strict';
import { readFileSync, readdirSync } from 'node:fs';
import test from 'node:test';
import { crestFile } from '../src/components/TeamCrest/crests.js';

test('cada clube das temporadas incluídas tem um escudo local', () => {
	const data = new URL('../../data/', import.meta.url);
	const files = new Set(readdirSync(new URL('../public/images/escudos/', import.meta.url)));
	const seasons = readdirSync(data).filter(name => /^brasileirao-\d{4}\.json$/.test(name));
	assert.ok(seasons.length > 0);
	const clubs = new Set();
	for (const season of seasons) {
		const rounds = JSON.parse(readFileSync(new URL(season, data), 'utf8'));
		for (const { clubs: { home, away } } of Object.values(rounds).flat()) {
			clubs.add(home);
			clubs.add(away);
		}
	}
	for (const club of clubs) {
		assert.ok(files.has(crestFile(club)), `Escudo ausente para ${club}`);
	}
});

test('distingue clubes de nomes parecidos e reconhece nomes históricos', () => {
	assert.notEqual(crestFile('América-MG'), crestFile('América-RN'));
	assert.notEqual(crestFile('Grêmio Prudente'), crestFile('Grêmio'));
	assert.equal(crestFile('ATLÉTICO-PR'), crestFile('Athletico-PR'));
	assert.equal(crestFile('Vasco da Gama'), crestFile('Vasco'));
});
