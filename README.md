# Loja Web

[![Abrir no GitHub Codespaces](https://github.com/codespaces/badge.svg)](https://codespaces.new/fiuzaheitor/loja-web-jdbc)

**Aluno:** Heitor Fiuza Oliveira

**Disciplina:** Programação para Web I

Loja virtual de equipamentos de informática feita com Servlets, JSP e JSTL. Os usuários, os produtos e os pedidos ficam no PostgreSQL e são acessados por classes DAO com JDBC. O usuário autenticado e o carrinho ficam na sessão (`usuarioLogado` e `carrinho`). Um `EncodingFilter` configura UTF-8 e um `AutenticacaoFilter` protege as páginas de compra. Um `ServletContextListener` registra a hora de início da aplicação e testa o banco, e um `HttpSessionListener` conta as sessões ativas. O fechamento do pedido grava o pedido e os itens numa única transação.

## Executar no GitHub Codespaces

1. Clique no botão **Abrir no GitHub Codespaces** acima, ou em **Code > Codespaces > Create codespace on main**.
2. Ao abrir, o Codespace executa `docker compose up --build -d`, que compila a aplicação com Maven, sobe o PostgreSQL e inicia o Tomcat na porta 8080.
3. Na aba **Portas**, a porta 8080 aparece com o nome "Loja". Para outra pessoa acessar, clique com o botão direito nela e escolha **Visibilidade da porta > Público**.
4. Abra o endereço da porta 8080.

Para acompanhar a aplicação: `docker compose logs -f app`. Para compilar sem Docker: `mvn package`.

## Executar no computador

Com Docker instalado, execute `docker compose up --build` na pasta do projeto e abra `http://localhost:8080`. Para parar, `docker compose down`.

## Credenciais de teste

- E-mail: `carlos@loja.test`
- Senha: `loja1234`

## Endpoints principais

| Método | Endpoint | Acesso | Descrição |
|---|---|---|---|
| GET | `/` | público | Página inicial, com "Olá, nome", hora de início e sessões ativas |
| GET, POST | `/login` | público | Formulário e autenticação pelo banco |
| GET | `/logout` | público | Encerra a sessão |
| GET | `/assets/*` | público | CSS |
| GET | `/produtos` | com login | Produtos ativos do PostgreSQL |
| GET, DELETE | `/carrinho` | com login | Mostra ou esvazia o carrinho da sessão |
| POST, DELETE | `/carrinho/itens?id=` | com login | Adiciona ou remove um produto |
| GET | `/checkout` | com login | Dados do cliente, itens, subtotais e total |
| POST | `/pedidos` | com login | Grava o pedido e limpa o carrinho |

Sem login, os endpoints protegidos redirecionam para `/login`.

## Testar o fechamento do pedido

1. Entre com as credenciais de teste.
2. Em **Produtos**, adicione um ou mais produtos ao carrinho.
3. No **Carrinho**, clique em **Finalizar compra**.
4. Confira nome, e-mail, itens e total em `/checkout` e clique em **Confirmar pedido**.
5. A página mostra o número do pedido e o carrinho fica vazio.
6. Para ver os registros no banco:

```bash
docker compose exec db psql -U loja -d loja -c "SELECT * FROM pedido" -c "SELECT * FROM pedido_item"
```

Os testes obrigatórios podem ser executados com a loja no ar:

```bash
sh src/test/testes.sh
```

## Capturas de tela

Página inicial com o usuário logado, a hora de início e as sessões ativas:

![Página inicial](docs/capturas/inicio.png)

Checkout:

![Checkout](docs/capturas/checkout.png)

Acesso a /produtos sem login, redirecionado para /login (janela anônima):

![Redirecionamento para /login](docs/capturas/redirecionamento-login.png)
