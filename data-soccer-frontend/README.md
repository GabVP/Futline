# Frontend do Futline

Interface em React, Vite e Styled Components, adaptada do [DataSoccer](https://github.com/the-riquelme/data-soccer-frontend).

Consulte o [guia do Futline](../README.md) para executar com Docker ou o [guia de desenvolvimento](../DESENVOLVIMENTO.md) para configurar a API e o banco separadamente.

Nesta pasta, use `npm ci` para instalar as dependências, `npm run dev` para iniciar o Vite e `npm run build` para gerar a versão de produção em `dist/`.

## Escudos

Os escudos em `public/images/escudos/` são servidos pelo próprio frontend. O arquivo `src/components/TeamCrest/crests.js` relaciona os nomes dos clubes e suas variações aos arquivos. Execute `node --test` nesta pasta para conferir a cobertura das temporadas, incluindo a grafia exata dos nomes de arquivo no Linux.

Além das 11 imagens originais do projeto, a coleção inclui 31 escudos do [Football Logos](https://football-logos.cc/pt/brazil/), os escudos de [Barueri](https://pt.wikipedia.org/wiki/Ficheiro:Gr%C3%AAmio_Barueri.png) e [Ipatinga](https://pt.wikipedia.org/wiki/Ficheiro:IpatingaFC.png) da Wikipédia e o [escudo do Grêmio Prudente de 2010](https://ge.globo.com/Esportes/Noticias/Times/Gremio_Prudente/0%2C%2CMUL1510874-17002%2C00.html) publicado pelo ge. Os escudos identificam os clubes e podem diferir da versão usada em cada ano.
