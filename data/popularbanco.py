import mysql.connector
import json
import os
import re
from pathlib import Path

from dotenv import load_dotenv

DATA_DIR = Path(__file__).resolve().parent
load_dotenv(DATA_DIR.parent / '.env')
if not os.getenv('DB_PASSWORD'):
    raise SystemExit('Defina DB_PASSWORD no .env ou no ambiente.')

DB_CONFIG = {
    'host': os.getenv('DB_HOST', '127.0.0.1'),
    'port': int(os.getenv('DB_PORT', '3307')),
    'user': os.getenv('DB_USER', 'futline'),
    'password': os.environ['DB_PASSWORD'],
    'database': os.getenv('DB_NAME', 'futline_db'),
    'charset': 'utf8mb4'
}

# Função agora aceita e insere o número do jogador
def get_or_create_player_id(cursor, player_name, team_id, position, number):
    if not player_name or not isinstance(player_name, str):
        return None
    player_name = player_name.strip()
    if not player_name:
        return None

    query = "SELECT id FROM jogadores WHERE nome = %s"
    cursor.execute(query, (player_name,))
    result = cursor.fetchone()

    if result:
        return result[0]
    else:
        # Adicionamos 'posicao' e 'numero' no INSERT
        insert_query = "INSERT INTO jogadores (nome, time_id, posicao, numero) VALUES (%s, %s, %s, %s)"
        cursor.execute(insert_query, (player_name, team_id, position, number))
        return cursor.lastrowid

# (O resto do script foi ajustado para passar a posição e o número)
def get_or_create_id(cursor, table, column_name, value):
    if value is None: return None
    if isinstance(value, str):
        value = value.strip()
        if not value: return None
    query = f"SELECT id FROM {table} WHERE {column_name} = %s"
    cursor.execute(query, (value,))
    result = cursor.fetchone()
    if result:
        return result[0]
    else:
        insert_query = f"INSERT INTO {table} ({column_name}) VALUES (%s)"
        cursor.execute(insert_query, (value,))
        return cursor.lastrowid

def processar_arquivos(cnx):
    cursor = cnx.cursor()
    json_files = sorted(DATA_DIR.glob('brasileirao-*.json'))
    if not json_files:
        raise FileNotFoundError('Nenhum arquivo brasileirao-*.json encontrado.')
    for arquivo in json_files:
        ano = int(arquivo.stem.split('-')[-1])
        cursor.execute('SELECT id FROM campeonatos WHERE ano = %s', (ano,))
        campeonato = cursor.fetchone()
        if campeonato:
            campeonato_id = campeonato[0]
            cursor.execute('SELECT 1 FROM partidas WHERE campeonato_id = %s LIMIT 1', (campeonato_id,))
            if cursor.fetchone():
                print(f'{ano} já possui partidas. Pulando a temporada.')
                continue
        else:
            cursor.execute('INSERT INTO campeonatos (ano, nome) VALUES (%s, %s)',
                           (ano, f'Campeonato Brasileiro {ano}'))
            campeonato_id = cursor.lastrowid
        print(f"\n--- Processando arquivo: {arquivo.name} ---")
        with arquivo.open(encoding='utf-8') as f:
            dados_ano = json.load(f)
            for rodada_num, partidas_rodada in dados_ano.items():
                print(f"  - Processando Rodada: {rodada_num}")
                match_rodada = re.search(r'\d+', rodada_num)
                if not match_rodada: continue
                rodada_int = int(match_rodada.group(0))
                for partida_info in partidas_rodada:
                    # ... (código de obter IDs de time, tecnico, estadio, etc. continua igual)
                    time_mandante_id = get_or_create_id(cursor, 'times', 'nome', partida_info.get('clubs', {}).get('home'))
                    time_visitante_id = get_or_create_id(cursor, 'times', 'nome', partida_info.get('clubs', {}).get('away'))
                    tecnico_mandante_id = get_or_create_id(cursor, 'tecnicos', 'nome', partida_info.get('coach', {}).get('home'))
                    tecnico_visitante_id = get_or_create_id(cursor, 'tecnicos', 'nome', partida_info.get('coach', {}).get('away'))
                    estadio_id = get_or_create_id(cursor, 'estadios', 'nome', partida_info.get('stadium'))
                    dia, mes, *ano_data = partida_info['date'].split('/')
                    ano_partida = int(ano_data[0]) if ano_data else ano
                    if ano_partida < 100:
                        ano_partida += 2000
                    data_partida_sql = f"{ano_partida}-{int(mes):02d}-{int(dia):02d}"
                    hora = partida_info.get('hour')
                    if hora == 'nan':
                        hora = None
                    partida_sql = "INSERT INTO partidas (campeonato_id, rodada, data_partida, hora_partida, time_mandante_id, time_visitante_id, tecnico_mandante_id, tecnico_visitante_id, estadio_id, gols_mandante, gols_visitante, formacao_mandante, formacao_visitante) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s)"
                    partida_valores = (campeonato_id, rodada_int, data_partida_sql, hora, time_mandante_id, time_visitante_id, tecnico_mandante_id, tecnico_visitante_id, estadio_id, int(partida_info.get('goals', {}).get('home', 0)), int(partida_info.get('goals', {}).get('away', 0)), partida_info.get('formation', {}).get('home'), partida_info.get('formation', {}).get('away'))
                    cursor.execute(partida_sql, partida_valores)
                    partida_id = cursor.lastrowid
                    
                    # Atualiza a criação de jogadores para passar o número
                    cards_info = partida_info.get('cards', {})
                    for tipo_cartao in ['yellow', 'red']:
                        for cartao in cards_info.get('home', {}).get(tipo_cartao, []):
                            jogador_id = get_or_create_player_id(cursor, cartao.get('player'), time_mandante_id, cartao.get('position'), cartao.get('number'))
                            if jogador_id: cursor.execute("INSERT INTO eventos_cartao (partida_id, jogador_id, time_id, tipo_cartao, minuto_cartao) VALUES (%s, %s, %s, %s, %s)", (partida_id, jogador_id, time_mandante_id, tipo_cartao.capitalize(), cartao.get('time')))
                        for cartao in cards_info.get('away', {}).get(tipo_cartao, []):
                            jogador_id = get_or_create_player_id(cursor, cartao.get('player'), time_visitante_id, cartao.get('position'), cartao.get('number'))
                            if jogador_id: cursor.execute("INSERT INTO eventos_cartao (partida_id, jogador_id, time_id, tipo_cartao, minuto_cartao) VALUES (%s, %s, %s, %s, %s)", (partida_id, jogador_id, time_visitante_id, tipo_cartao.capitalize(), cartao.get('time')))

                    goals_player_data = partida_info.get('goalsPlayer', {}); home_goals, away_goals = [], []
                    if isinstance(goals_player_data, dict): home_goals, away_goals = goals_player_data.get('home', []), goals_player_data.get('away', [])
                    for gol_info in home_goals:
                        jogador_id = get_or_create_player_id(cursor, gol_info.get('player'), time_mandante_id, None, None)
                        for minuto in gol_info.get('gols', []):
                            cursor.execute("INSERT INTO eventos_gol (partida_id, jogador_id, time_id, minuto_gol) VALUES (%s, %s, %s, %s)", (partida_id, jogador_id, time_mandante_id, minuto))
                    for gol_info in away_goals:
                        jogador_id = get_or_create_player_id(cursor, gol_info.get('player'), time_visitante_id, None, None)
                        for minuto in gol_info.get('gols', []):
                            cursor.execute("INSERT INTO eventos_gol (partida_id, jogador_id, time_id, minuto_gol) VALUES (%s, %s, %s, %s)", (partida_id, jogador_id, time_visitante_id, minuto))
                    
    cnx.commit()
    cursor.close()
    print("\nProcesso concluído com sucesso!")

if __name__ == "__main__":
    try:
        cnx = mysql.connector.connect(**DB_CONFIG)
        print("Conectado ao banco de dados MySQL.")
        processar_arquivos(cnx)
    except mysql.connector.Error as err:
        raise SystemExit(f"Erro ao conectar ou processar: {err}") from err
    finally:
        if 'cnx' in locals() and cnx.is_connected():
            cnx.close()
