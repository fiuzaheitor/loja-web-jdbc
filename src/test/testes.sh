#!/bin/sh
# Testes obrigatórios da Prova 4. Uso: sh src/test/testes.sh [endereço da loja]
set -eu
base=${1:-http://localhost:8080}
pasta=$(mktemp -d)
trap 'rm -rf "$pasta"' EXIT
cookies="$pasta/cookies"

loja() {
    curl -sS -b "$cookies" -c "$cookies" "$@"
}

ok() {
    echo "OK: $1"
}

# Lê o contador sempre pela mesma sessão, para a leitura não criar sessões novas
sessoes() {
    curl -sS -b "$pasta/observador" -c "$pasta/observador" "$base/" | sed -n 's/.*Sessões ativas: \([0-9][0-9]*\).*/\1/p'
}

for recurso in /produtos /carrinho /carrinho/itens /checkout /pedidos; do
    destino=$(curl -sS -o /dev/null -w '%{redirect_url}' "$base$recurso")
    case "$destino" in
        */login) ;;
        *) echo "FALHOU: $recurso sem login foi para '$destino'"; exit 1 ;;
    esac
done
ok "recursos protegidos sem login redirecionam para /login"

test "$(curl -sS -o /dev/null -w '%{http_code}' "$base/assets/css/style.css")" = 200
ok "/assets/* não é bloqueado pelo filtro"

sessoes > /dev/null
antes=$(sessoes)
loja -d 'email=carlos@loja.test&senha=errada' "$base/login" | grep -q 'E-mail ou senha inválida'
ok "login inválido é recusado"

loja -o /dev/null -d 'email=carlos@loja.test&senha=loja1234' "$base/login"
loja "$base/" | grep -q 'Olá, Carlos Lima'
ok "login com usuário do PostgreSQL"

produtos=$(loja "$base/produtos")
printf '%s\n' "$produtos" | grep -q 'Teclado Mecânico'
id=$(printf '%s\n' "$produtos" | sed -n 's/.*name="id" value="\([0-9][0-9]*\)".*/\1/p' | head -n 1)
ok "produtos vêm do banco"

loja -o /dev/null -d "id=$id" "$base/carrinho/itens"
loja -o /dev/null -d "id=$id" "$base/carrinho/itens"
loja "$base/carrinho" | grep -q 'Quantidade</span><strong>2</strong>'
ok "produtos adicionados ao carrinho"

checkout=$(loja "$base/checkout")
printf '%s\n' "$checkout" | grep -q 'carlos@loja.test'
printf '%s\n' "$checkout" | grep -q '<td>2</td>'
ok "/checkout mostra cliente e itens"

pedido=$(loja -d '' "$base/pedidos" | sed -n 's/.*Pedido nº \([0-9][0-9]*\).*/\1/p')
test -n "$pedido"
ok "pedido $pedido confirmado"

if command -v docker > /dev/null 2>&1; then
    itens=$(docker compose exec -T db psql -U loja -d loja -tAc \
        "SELECT count(*) FROM pedido p JOIN pedido_item i ON i.pedido_id = p.id WHERE p.id = $pedido AND i.quantidade = 2")
    test "$itens" = 1
    ok "pedido e pedido_item gravados no PostgreSQL"
fi

loja "$base/carrinho" | grep -q 'Seu carrinho está vazio'
ok "carrinho vazio depois do pedido"

durante=$(sessoes)
test "$durante" -eq $((antes + 1))
loja -o /dev/null "$base/logout"
test "$(sessoes)" -eq "$antes"
destino=$(loja -o /dev/null -w '%{redirect_url}' "$base/produtos")
case "$destino" in */login) ;; *) exit 1 ;; esac
ok "logout invalida a sessão e o contador de sessões acompanha"

echo "Todos os testes passaram."
