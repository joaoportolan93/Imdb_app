# 🎬 IMDB App

<div align="center">

![IMDB App Banner](https://img.shields.io/badge/IMDB-App-yellow?style=for-the-badge&logo=imdb&logoColor=black)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)
[![GitHub Stars](https://img.shields.io/github/stars/joaoportolan93/Imdb_app?style=for-the-badge)](https://github.com/joaoportolan93/Imdb_app/stargazers)
[![GitHub Issues](https://img.shields.io/github/issues/joaoportolan93/Imdb_app?style=for-the-badge)](https://github.com/joaoportolan93/Imdb_app/issues)

**Uma aplicação moderna para buscar, explorar e gerenciar informações sobre filmes e séries.**

[Demo](#demo) • [Funcionalidades](#-funcionalidades) • [Instalação](#-instalação) • [Uso](#-uso) • [Tecnologias](#-tecnologias) • [Contribuir](#-contribuindo)

</div>

---

## 📋 Sobre o Projeto

O **IMDB App** é uma aplicação desenvolvida para proporcionar uma experiência intuitiva e completa na busca e exploração de informações sobre filmes, séries e TV shows. Utilizando APIs confiáveis, o projeto oferece dados atualizados sobre elenco, avaliações, sinopses e muito mais.

### 🎯 Objetivos

- Facilitar a busca de filmes e séries
- Fornecer informações detalhadas e atualizadas
- Oferecer uma interface moderna e responsiva
- Proporcionar uma experiência de usuário otimizada

---

## ✨ Funcionalidades

- 🔍 **Busca Avançada**: Pesquise filmes e séries por título, gênero ou ano
- 🎭 **Detalhes Completos**: Visualize informações detalhadas incluindo elenco, diretor, sinopse e avaliações
- ⭐ **Avaliações IMDB**: Acesse ratings oficiais do IMDB
- 📱 **Design Responsivo**: Interface adaptável para desktop, tablet e mobile
- 🌙 **Modo Escuro**: Alternância entre temas claro e escuro
- 💾 **Favoritos**: Salve seus filmes e séries preferidos
- 🎬 **Categorias**: Explore conteúdo por gênero e popularidade
- 🔄 **Atualizações em Tempo Real**: Dados sempre atualizados através da API

---

## 🚀 Instalação

### Pré-requisitos

Antes de começar, certifique-se de ter instalado em sua máquina:

- [Node.js](https://nodejs.org/) (v14 ou superior)
- [npm](https://www.npmjs.com/) ou [yarn](https://yarnpkg.com/)
- [Git](https://git-scm.com/)

### Passo a Passo

1. **Clone o repositório**

```bash
git clone https://github.com/joaoportolan93/Imdb_app.git
```

2. **Acesse o diretório do projeto**

```bash
cd Imdb_app
```

3. **Instale as dependências**

```bash
npm install
# ou
yarn install
```

4. **Configure as variáveis de ambiente**

Crie um arquivo `.env` na raiz do projeto e adicione sua chave da API:

```env
REACT_APP_API_KEY=sua_chave_api_aqui
REACT_APP_API_BASE_URL=https://api.themoviedb.org/3
```

> 💡 **Dica**: Obtenha sua chave de API gratuitamente em [OMDB API](http://www.omdbapi.com/apikey.aspx) ou [TMDB](https://www.themoviedb.org/settings/api)

5. **Inicie o servidor de desenvolvimento**

```bash
npm start
# ou
yarn start
```

6. **Acesse a aplicação**

Abra seu navegador e acesse: `http://localhost:3000`

---

## 💻 Uso

### Busca de Filmes

```javascript
// Exemplo de busca
searchMovie("Inception");
```

### Obter Detalhes

```javascript
// Obter informações detalhadas de um filme
getMovieDetails(movieId);
```

### Adicionar aos Favoritos

```javascript
// Salvar filme nos favoritos
addToFavorites(movie);
```

---

## 🛠️ Tecnologias

Este projeto foi desenvolvido utilizando as seguintes tecnologias:

### Frontend
- [React.js](https://reactjs.org/) - Biblioteca JavaScript para construção de interfaces
- [React Router](https://reactrouter.com/) - Roteamento de páginas
- [Axios](https://axios-http.com/) - Cliente HTTP para requisições
- [Styled Components](https://styled-components.com/) - Estilização de componentes
- [React Icons](https://react-icons.github.io/react-icons/) - Biblioteca de ícones

### APIs
- [OMDB API](http://www.omdbapi.com/) - API de dados de filmes
- [TMDB API](https://www.themoviedb.org/documentation/api) - The Movie Database API

### Ferramentas de Desenvolvimento
- [ESLint](https://eslint.org/) - Linter para JavaScript
- [Prettier](https://prettier.io/) - Formatador de código
- [Git](https://git-scm.com/) - Controle de versão

---

## 📁 Estrutura do Projeto

```
Imdb_app/
├── public/
│   ├── index.html
│   └── favicon.ico
├── src/
│   ├── components/
│   │   ├── Header/
│   │   ├── MovieCard/
│   │   ├── SearchBar/
│   │   └── Footer/
│   ├── pages/
│   │   ├── Home/
│   │   ├── Details/
│   │   └── Favorites/
│   ├── services/
│   │   └── api.js
│   ├── styles/
│   │   └── global.css
│   ├── utils/
│   │   └── helpers.js
│   ├── App.js
│   └── index.js
├── .env.example
├── .gitignore
├── package.json
└── README.md
```

---

## 🤝 Contribuindo

Contribuições são sempre bem-vindas! Para contribuir com o projeto:

1. Faça um Fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abra um Pull Request

### Diretrizes de Contribuição

- Siga o padrão de código existente
- Escreva mensagens de commit claras e descritivas
- Adicione testes quando aplicável
- Atualize a documentação conforme necessário

---

## 📝 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

## 👨‍💻 Autor

<div align="center">

### João Portolan

[![GitHub](https://img.shields.io/badge/GitHub-joaoportolan93-181717?style=for-the-badge&logo=github)](https://github.com/joaoportolan93)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Profile-0077B5?style=for-the-badge&logo=linkedin)](https://linkedin.com/in/joaoportolan93)
[![Email](https://img.shields.io/badge/Email-Contact-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:joaoportolan93@gmail.com)

**Desenvolvedor Full Stack apaixonado por criar experiências web incríveis**

</div>

---

## 🙏 Agradecimentos

- [OMDB API](http://www.omdbapi.com/) - Fornecimento de dados
- [TMDB](https://www.themoviedb.org/) - API e recursos
- [React Community](https://reactjs.org/community/support.html) - Suporte e documentação
- Todos os contribuidores que ajudaram no projeto

---

## 📊 Status do Projeto

![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow?style=for-the-badge)

### Roadmap

- [x] Configuração inicial do projeto
- [x] Implementação da busca de filmes
- [x] Página de detalhes
- [ ] Sistema de favoritos completo
- [ ] Integração com mais APIs
- [ ] Implementação de testes
- [ ] Deploy em produção

---

## 📞 Suporte

Se você tiver alguma dúvida ou problema, sinta-se à vontade para:

- Abrir uma [issue](https://github.com/joaoportolan93/Imdb_app/issues)
- Entrar em contato através do [email](mailto:joaoportolan93@gmail.com)
- Consultar a [documentação](https://github.com/joaoportolan93/Imdb_app/wiki)

---

<div align="center">

**Desenvolvido com ❤️ por [João Portolan](https://github.com/joaoportolan93)**

⭐ Se este projeto foi útil para você, considere dar uma estrela!

</div>
