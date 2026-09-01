# Aula 004 — Roteiro de Aula Exploratória Prática (Capítulo 4)

**Disciplina:** Paradigmas de Linguagens de Programação<br>
**Professor:** Munif Gebara Junior<br>
**Aluno:** João Miguel Silva Salvalagio<br>
**RA:** 26014105-2<br>
**Tema:** Análise léxica e análise sintática em Java (SEBESTA, Capítulo 4)

---

## Sobre esta entrega

Este documento reúne as evidências das 5 estações do roteiro exploratório prático. Cada estação corresponde a um programa Java em `Aula004/0X-.../Main.java`, com `ALUNO` e `RA` preenchidos, executado (ou compilado, na Estação 3) exatamente como pedido pelo roteiro, com as personalizações solicitadas (iniciais do aluno, dígitos do RA).

Os seis prints exigidos estão em `Aula004/evidencias/` e reproduzidos abaixo, cada um mostrando o trecho de código relevante e o console com a execução real.

---

## Checklist dos arquivos

- [x] `01_tokens.png` mostra a entrada personalizada e a lista de tokens.
- [x] `02_lexico.png` mostra palavra reservada, identificador e erro léxico.
- [x] `03_erro_compilador.png` mostra uma tentativa que falhou.
- [x] `04_programa_corrigido.png` mostra a execução depois dos reparos.
- [x] `05_descendente.png` mostra `expr`, `term` ou `factor` no rastreamento.
- [x] `06_ascendente.png` mostra `PILHA`, `ENTRADA`, `ACAO` e `ACCEPT`.

## O que cada print mostra

- [x] Identificação (ALUNO/RA) visível no código ou no console.
- [x] A alteração pedida na estação está visível.
- [x] O console/mensagem do compilador está legível.
- [x] Nenhum trecho principal da evidência foi cortado.
- [x] Nomes de arquivo exatamente como pedidos.

---

## Estação 1 — De caracteres a lexemas e tokens

**Arquivo:** `01-lexemas-tokens/Main.java`

Entrada personalizada: `mg` trocado pelas iniciais do aluno (`jmss`) e `25` pelos dois últimos dígitos do RA (`05`):

```java
static final String ENTRADA = "total_jmss = valor + 05;";
```

![Estação 1](evidencias/01_tokens.png)

**Observação:** `total_jmss` é um lexema; `IDENTIFICADOR` é o token (categoria) atribuído a ele. Lexema e token não são a mesma coisa — confirmado no console: cada lexema da entrada foi listado ao lado do seu token correspondente (`IDENTIFICADOR`, `ATRIBUICAO`, `OPERADOR_ADITIVO`, `NUMERO_INTEIRO`, `PONTO_VIRGULA`).

---

## Estação 2 — O que o analisador léxico reconhece

**Arquivo:** `02-classes-reservadas/Main.java`

Identificador personalizado: `nota_jmss` (iniciais do aluno).

![Estação 2](evidencias/02_lexico.png)

**Observações confirmadas no console:**
- Espaços adicionais (Teste B) não criaram novos tokens em relação ao Teste A.
- O comentário `// comentario de teste` foi ignorado pelo analisador.
- `int`/`while` foram classificados como `PALAVRA_RESERVADA`; `inteiro`/`intValor` como `IDENTIFICADOR` — mesmo compartilhando o prefixo.
- O caractere `#` (Teste D) foi rejeitado como `ERRO_LEXICO`.

---

## Estação 3 — Quando o compilador encontra erros

**Arquivo:** `03-diagnosticos/Main.java`

### Primeira compilação (com os 3 erros propositais)

![Estação 3 — erro](evidencias/03_erro_compilador.png)

O compilador aponta exatamente as 3 linhas com problema:
- Linha 7: `';' expected` — texto entre aspas correto, mas faltando o ponto e vírgula final da instrução (estrutura sintática incompleta).
- Linha 10: `')' expected` — parêntese da condição do `while` não fechado (estrutura sintática incompleta).
- Linha 15: `unclosed string literal` — aspas do texto não fechadas (problema na formação de um elemento léxico, o próprio literal de string).

### Depois dos reparos (`CORRIGIR 1/2/3`)

![Estação 3 — corrigido](evidencias/04_programa_corrigido.png)

Após adicionar o `;`, fechar o parêntese e fechar as aspas, o programa compilou e executou sem erros, imprimindo a contagem de 0 a 2 e a mensagem final com o RA.

**Classificação:**
- Aspas não fechadas → problema **léxico** (formação de um lexema/elemento léxico).
- `;`/`)` ausentes → problema **sintático** (estrutura da instrução incompleta).

---

## Estação 4 — Parser descendente recursivo

**Arquivo:** `04-parser-descendente/Main.java`

Entrada personalizada: `5` trocado pelo último dígito não nulo do RA `26014105-2` → `5` (o próprio último dígito da parte numérica já é não nulo):

```java
static final String ENTRADA = "(5 + 3) * 4";
```

![Estação 4](evidencias/05_descendente.png)

**Observações confirmadas no console:**
- O rastreamento mostra `ENTRANDO`/`SAINDO` para `expr()`, `term()` e `factor()`, incluindo a chamada recursiva de `expr()` dentro de `factor()` ao encontrar `(`.
- A multiplicação (`* 4`) é resolvida dentro de `term()` antes de `expr()` finalizar — resultado final `32`, com `ENTRADA ACEITA`.
- Na entrada inválida `2 + * 4`, o erro ocorre em `factor()` com o token de lookahead `'*'` na posição 2 — um operador não pode iniciar um fator.
- A recursão à esquerda (`DEMONSTRAR_RECURSAO_ESQUERDA`) foi testada como `true` e depois restaurada para `false`: uma regra que chamaria a si mesma antes de consumir um token entraria em loop infinito nesse tipo de parser.

---

## Estação 5 — Parser ascendente: deslocar e reduzir

**Arquivo:** `05-parser-ascendente/Main.java`

![Estação 5](evidencias/06_ascendente.png)

**Observações confirmadas no console:**
- `id+id*id`: sequência de `SHIFT`/`REDUCE` reduz `id` → `F` → `T` → `E`, desloca `+`, repete para o segundo `id`, desloca `*`, reduz o terceiro `id`, aplica `REDUCE T -> T * F` e por fim `REDUCE E -> E + T`, terminando em `ACCEPT`.
- `id+*id`: após reduzir o primeiro `id` até `E` e deslocar `+`, o parser tenta deslocar `*` sem um operando antes dele; a pilha chega a `$ E + * E` sem nenhuma ação válida, resultando em `ERROR`.
- **Comparação das direções:** o parser descendente (Estação 4) parte de `expr` e desce em direção aos tokens; o ascendente parte dos tokens e sobe, via reduções, até o símbolo inicial `E`. `SHIFT` desloca entrada para a pilha; `REDUCE` substitui uma sequência reconhecida pelo lado esquerdo de uma regra; `ACCEPT` conclui a análise.

---

## Síntese final

O analisador léxico transforma a sequência de caracteres do código-fonte em tokens (Estações 1 e 2); o compilador usa esses tokens para verificar a gramática da linguagem, reportando erros léxicos e sintáticos precisos quando a estrutura não é respeitada (Estação 3); e a análise sintática propriamente dita pode ser feita em duas direções — descendente, partindo da regra mais geral (Estação 4), ou ascendente, partindo dos tokens e reduzindo até o símbolo inicial (Estação 5). As duas abordagens chegam ao mesmo resultado por caminhos opostos.

**Referência conceitual:** SEBESTA, Robert W. *Conceitos de Linguagens de Programação*. 11. ed. Capítulo 4 — Análise léxica e sintática.

---

Um guia de estudo resumido sobre o Capítulo 4 (para revisão) está em `guia-estudo-analise-lexica-sintatica.pdf`.
