# Day 1 — Tipos, operadores, casting

## O que revisei
- tipos primitivos (double)
- operadores aritméticos (+, -, *, /, %)
- casting implícito (int → double)
- Scanner com Locale.ENGLISH

## O que travei
- diferença entre % (módulo) e porcentagem
- posição do try/catch — tem que envolver os nextDouble, não os println
- catch genérico (RuntimeException) não trata nada — precisa específico
- nextInt vs nextDouble (nextInt não aceita decimal)
- fechamento de chaves do main (método dentro de método não existe)

## O que aprendi
- % é módulo (resto); porcentagem é (n1 * n2) / 100
- try envolve a leitura dos dados (nextDouble)
- catch específico (InputMismatchException) > catch genérico
- catch (RuntimeException e) { throw new RuntimeException(e); } é anti-pattern — não trata, só re-lança
- nextDouble aceita decimal; nextInt não
- scanner.close() fecha o recurso
- sempre testar TODOS os métodos no main, não só um
- toda vez que escrever método, chamar ele com valores conhecidos pra ver se funciona