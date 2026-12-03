# Questão 1 – Configuração (Padrão Singleton)

Lista Avaliativa II – Padrões de Projetos Orientados a Objetos.

**Problema:** o software deve ler o arquivo de configuração do jogo **uma única vez**,
mantê-lo em memória e permitir que vários componentes (inclusive em chamadas
simultâneas) acessem os campos individualmente.

**Padrão:** Singleton.

## Como executar

```bash
javac -d out src/*.java
java -cp out Main        # rodar a partir da raiz do repositório (onde está o config.ini)
```

## Estrutura

| Arquivo | Papel |
|---|---|
| `config.ini` | Arquivo de configuração do enunciado |
| `src/ConfiguracaoJogo.java` | **Singleton**: modela o arquivo, lê uma única vez e expõe getters por campo |
| `src/Main.java` | Simula vários componentes acessando ao mesmo tempo e imprime todos os campos |

## Decisões importantes

1. **Construtor privado + `getInstance()`** — ninguém cria outra instância.
2. **Leitura no construtor** — como o construtor roda uma vez, o arquivo é lido uma vez; depois tudo vem da memória.
3. **Separação pelo primeiro `=`** — o `split("=")` quebrava com `WorkingDirectory=` (vazio) e cortava o `=` final do Base64 de `WindowInfo`.
4. **Holder idiom** — torna o Singleton seguro para threads sem `synchronized`.

A evolução completa está no histórico de commits. Os prompts usados com a IA estão em [prompts.md](prompts.md).
