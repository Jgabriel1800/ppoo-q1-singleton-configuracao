# Prompts utilizados – Questão 1 – Singleton (Configuração)

Ferramenta: **Claude (Anthropic)**.

**Como a IA foi usada nesta questão**

- **01/12/2026, primeira tentativa:** pedimos à IA a solução completa da lista inteira, com o prompt:
  *"Faça essa lista de atividades, pode criar o repositório no meu github para cada questão, faça todas elas
  de acordo com o que a atividade precisa..."*. O código gerado e os nossos ajustes estão no histórico de commits.
- **02/12/2026, do jeito que o enunciado pede:** refizemos o processo pedindo **passo a passo**, e não a
  solução pronta, e perguntando a causa de cada problema que apareceu ao rodar o código. Os prompts abaixo
  são esses, com o texto exato que enviamos e um resumo da resposta da IA. Cada um está ligado à etapa
  (commit) que ele explica.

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
