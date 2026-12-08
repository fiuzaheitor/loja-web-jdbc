# Loja Web

Na pasta do projeto, execute `docker compose up --build` e abra `http://localhost:8080`.

Para testar o login, use `cliente@loja.test` com a senha `loja1234`.

O PostgreSQL guarda os produtos, os usuários e os itens do carrinho. Ao entrar na conta, os itens escolhidos como visitante se somam aos que já estavam salvos. Para parar os serviços e manter os dados, execute `docker compose down`.

Com a loja aberta, execute `sh src/test/carrinho.sh` para testar o carrinho de um visitante.
