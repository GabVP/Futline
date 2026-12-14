# Desenvolvimento local do Futline

O [README](README.md) descreve a execução completa com Docker. Para executar os componentes separadamente, prepare o `.env` na raiz com base no [modelo](.env.example). Mantenha as senhas fora do Git. Use valores alfanuméricos sem aspas para que Spring, Python e Compose leiam os mesmos valores. As variáveis `VITE_*` ficam visíveis no navegador.

## Banco e importação

Para iniciar apenas o MySQL do Compose, execute `docker compose up -d --wait db`. Por padrão, o banco fica disponível em `127.0.0.1:3307`. A criação das tabelas e a definição das senhas ocorrem na inicialização de um volume novo. Mudanças no arquivo SQL ou no `.env` não alteram um banco já criado.

Se preferir um MySQL 8 próprio, ajuste `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER` e `DB_PASSWORD`. Crie um banco vazio, selecione-o e execute [SQL/create.sql](SQL/create.sql) nele. A API não altera o esquema.

Com Python 3.13, a partir da raiz no PowerShell, execute

```powershell
python -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r data/requirements.txt
.\.venv\Scripts\python.exe data/popularbanco.py
```

O importador grava os dados em uma transação e pula temporadas que já tenham partidas, inclusive cargas parciais feitas por outros meios. A carga completa contém 21 campeonatos e 8.405 partidas.

## API e frontend

Com Java 17, execute o teste e inicie a API na pasta do Maven Wrapper.

```powershell
Set-Location api/api
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

Em outro terminal, a partir da raiz, use Node.js 22 e npm para iniciar a interface.

```powershell
Set-Location data-soccer-frontend
npm.cmd ci
npm.cmd run dev
```

O Vite lê o `.env` da raiz e encaminha `/api` para a porta `API_PORT`. Confira a [interface](http://localhost:5173) e a [lista de campeonatos](http://localhost:8080/api/campeonatos). Para gerar os arquivos de produção, execute `npm.cmd run build` na pasta do frontend. Se publicar a interface em outra origem sem proxy, defina `VITE_API_URL` com a URL completa terminada em `/api` antes do build e configure `FRONTEND_ORIGIN` na API.

## Versionamento

Mantenha juntos o código, o SQL, os JSONs, o Maven Wrapper, o `package-lock.json`, o `requirements.txt`, os arquivos Docker e o `.env.example`. Confira `git status --short --ignored` antes do primeiro commit. O `.env`, a pasta local `.local/`, o arquivo `api.zip`, as dependências instaladas e os resultados de compilação ficam fora do Git.
