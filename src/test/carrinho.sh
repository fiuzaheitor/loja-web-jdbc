set -eu
base=${1:-http://localhost:8080}
cookies=$(mktemp)
trap 'rm -f "$cookies"' EXIT

loja() {
    curl -fsS -b "$cookies" -c "$cookies" "$@"
}

produtos=$(loja "$base/produtos")
id=$(printf '%s\n' "$produtos" | sed -n 's/.*name="id" value="\([0-9][0-9]*\)".*/\1/p' | head -n 1)
test -n "$id"
loja -d "id=$id" "$base/carrinho/itens" > /dev/null
loja -d "id=$id" "$base/carrinho/itens" > /dev/null
loja "$base/carrinho" | grep -q 'Quantidade</span><strong>2</strong>'
loja -X DELETE "$base/carrinho/itens?id=$id"
loja "$base/carrinho" | grep -q 'Seu carrinho está vazio'
loja -d "id=$id" "$base/carrinho/itens" > /dev/null
loja -X DELETE "$base/carrinho"
loja "$base/carrinho" | grep -q 'Seu carrinho está vazio'
echo 'Carrinho verificado.'
