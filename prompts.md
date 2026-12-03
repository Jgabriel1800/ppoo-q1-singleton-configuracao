# Prompts utilizados – Questão 1 – Singleton (Configuração)

Ferramenta: **Claude (Anthropic)**.

Cada prompt abaixo traz o texto exato enviado, um resumo da resposta da IA, o que fizemos com ela e o commit (etapa) relacionado.

---

## Prompt 1 – Passo a passo

**Prompt enviado:**
> Me dê um passo a passo, sem código pronto, para ler um arquivo de configuração uma única vez usando o padrão Singleton em Java.

**Resumo da resposta da IA:**
1. Criar uma classe que represente o arquivo, com um atributo por chave, no tipo adequado (número, texto, boolean para 0/1), e um getter para cada um.
2. Tornar o construtor `private`, para que ninguém crie a classe com `new`.
3. Criar um atributo estático que guarda a única instância e um método estático `getInstance()` que a devolve.
4. Fazer a leitura do arquivo dentro do construtor: ler linha a linha, separar chave e valor e converter os tipos. Como o construtor roda uma vez só, o arquivo também é lido uma vez só.
5. Criar um `main` que chama `getInstance()`, imprime os campos e compara duas chamadas para mostrar que a instância é a mesma.

**O que fizemos com isso / por que melhora:** Seguimos os passos 1 a 5 na ordem, um commit para cada passo.

**Commit relacionado:** Etapas 1, 2 e 3

---

## Prompt 2 – Problema encontrado

**Prompt enviado:**
> Separei cada linha do arquivo com split("=") e deu ArrayIndexOutOfBoundsException na linha WorkingDirectory=. Por que isso acontece e como separar chave e valor corretamente?

**Resumo da resposta da IA:**
- `split` descarta as strings vazias no final do resultado. `"WorkingDirectory="` vira um vetor com **um** elemento só, e acessar a posição `[1]` estoura o índice.
- Há um segundo problema, silencioso: `WindowInfo` e `LVWindowInfo` são Base64 e terminam com `=`. O `split` corta esse `=` e o valor fica corrompido sem nenhum erro.
- Soluções: separar só no **primeiro** `=`, com `indexOf('=')` + `substring`, ou usar `split("=", 2)`. Também é bom ignorar linhas em branco.

**O que fizemos com isso / por que melhora:** Trocamos o `split` por `indexOf('=')`: o valor vazio vira `""` e o Base64 fica intacto.

**Commit relacionado:** Etapa 4

---

## Prompt 3 – Problema encontrado

**Prompt enviado:**
> Meu getInstance() usa if (instancia == null). Isso é seguro com várias threads? Quais alternativas existem?

**Resumo da resposta da IA:**
- Não é seguro. Entre o `if` e a atribuição, duas threads podem passar ao mesmo tempo, criar **duas** instâncias e ler o arquivo duas vezes, o que quebra o Singleton.
- Alternativas:
  - `synchronized` no método: simples, mas paga o custo de sincronização em toda chamada;
  - *double-checked locking* com `volatile`;
  - inicialização antecipada (`static final`);
  - idioma **Holder**: uma classe interna estática com a instância, que é lazy e thread-safe porque a JVM garante que uma classe é inicializada uma vez só;
  - `enum`.

**O que fizemos com isso / por que melhora:** Escolhemos o Holder, que é thread-safe sem `synchronized` e continua lazy. O `main` agora dispara 5 threads para demonstrar.

**Commit relacionado:** Etapa 5

---

*Observação: a primeira versão do código foi gerada a partir de um pedido da solução completa (01/12); os prompts acima foram feitos em 02/12 para refazer o processo passo a passo e entender cada ajuste.*
