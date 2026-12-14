# Day 2 — Operadores lógicos, if/else, switch

## O que revisei
- operadores lógicos (||, &&)
- if / else if / else
- switch com case agrupado (case 9: case 10:)
- conversão (int) para switch funcionar com double
- validação com return (encerra o programa na hora)

## O que travei
- validação com return — a versão anterior deixava o programa seguir mesmo com nota inválida
- switch não aceita double — precisa de (int) cast
- ternário — não escrevi (sei ler a sintaxe: cond ? a : b)

## O que aprendi
- switch aceita int, char, String, enum — NÃO aceita double
- case 9: case 10: agrupa dois casos no mesmo bloco
- break no switch evita fall-through (cair no case de baixo)
- validação com return encerra o main na hora — evita executar o resto
- else if (nota < 5) pode ser só else (último caso já coberto)
- catch (RuntimeException) funciona mas é genérico — captura até bug (NullPointerException, etc.). Semana 4 aprofunda exceções específicas
- ternário é if/else em uma linha — sei LER, não escrevi
- nome de classe em Java é PascalCase (OperadoresLogicos, não operadoresLogicos)