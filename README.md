<h1 align="center">
  <img src="data-soccer-frontend/public/images/logo-ball.png" width="48" alt="">
  <br>
  Futline
</h1>

<p align="center">
  <strong>21 temporadas do Brasileirão · 8.405 partidas · 2003 a 2023</strong>
</p>

O Futline é uma aplicação web para explorar o histórico do Campeonato Brasileiro. Você pode consultar a classificação de uma temporada, rever os placares de uma rodada e descobrir quem mais marcou pelo seu time naquele ano.

Este é um projeto feito para a disciplina de programação desenvolvido no início de 2025. Resolvi publicá-lo agora para atualizar um pouco do meu portifólio e visualizar melhor meu desenvolvimento como profissional ao longo do tempo.

## Como usar

Na página inicial, clique em **Acompanhe já!** para abrir a **Classificação**. Escolha o ano no seletor acima da tabela. Cada tela abre na temporada mais recente, então confira o ano ao mudar de seção.

### Exemplo de consulta da temporada de 2023

1. Em **Classificação**, selecione **Campeonato Brasileiro de 2023** e localize o Palmeiras. A coluna **GP** (gols pró) mostra os 64 gols que o time marcou na temporada.
2. Em **Partidas**, digite `1` no campo **Buscar rodada**. Você verá o placar da estreia do Palmeiras no Allianz Parque, **Palmeiras 2 x 1 Cuiabá**.
3. Em **Times**, busque por `Palmeiras` para ver o retrospecto do clube e o artilheiro da temporada. Clique em **Ver Elenco** para consultar os jogadores com gols ou cartões registrados pelo time naquele ano.
4. Em **Estatísticas**, veja os gols por posição dos jogadores e compare o desempenho de mandantes e visitantes em todo o campeonato. Os gráficos mostram os gols por rodada e os totais de vitórias, empates e derrotas.

<sub>O banco de dados possui pequenas lacunas em alguns registros.</sub>

## Como executar localmente

Com o Docker em execução e o Docker Compose instalado, abra um terminal na raiz do repositório.

1. Se o arquivo `.env` ainda não existir, copie [`.env.example`](.env.example) e renomeie a cópia para `.env`.
2. No `.env`, defina senhas diferentes para `DB_PASSWORD` e `MYSQL_ROOT_PASSWORD`, sem aspas.
3. Inicie os serviços com o comando abaixo.

   ```sh
   docker compose up --build -d
   ```

Na primeira execução, o MySQL cria as tabelas e o importador carrega as temporadas antes de a API iniciar. Para acompanhar a importação, use `docker compose logs -f importador`.

Quando os serviços estiverem prontos, abra o [Futline](http://localhost:5173) no navegador. Com as portas padrão, você também pode consultar a [lista de temporadas em JSON](http://localhost:8080/api/campeonatos).

Para encerrar os serviços e manter os dados no volume do MySQL, execute `docker compose down`.

## Estrutura do projeto

| Componente | Função |
| --- | --- |
| [Interface](data-soccer-frontend/src/) | A interface usa React e Styled Components, com gráficos em Recharts e compilação pelo Vite. |
| [API](api/api/src/main/java/br/com/futline/api/) | A API em Java 17 com Spring Boot fornece os dados das partidas e calcula a classificação e as estatísticas. |
| [Dados e importação](data/) | O script Python lê os arquivos JSON de cada temporada e grava os dados no MySQL. |
| [Banco de dados](SQL/create.sql) | O script SQL define as tabelas e os relacionamentos no MySQL 8.4. |
