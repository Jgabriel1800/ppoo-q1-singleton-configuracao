# Uso de IA nesta questão – Singleton (Configuração)

A lista exige o uso de IA e a documentação de todo o uso. Ferramenta usada: **Claude (Anthropic)**,
em 01/12/2026. Cada passo proposto pela IA corresponde a um commit, listado na tabela abaixo.

## Prompt utilizado

> Faça essa lista de atividades, pode criar o repositório no meu github para cada questão, faça todas
> elas de acordo com o que a atividade precisa. Além de fazer tudo preciso que crie um script para eu e
> meu amigo David explicar as modificações que foram feitas e mandar para o professor.

(Anexos enviados junto: `Lista_Avaliativa_II.pdf` e `pagamento.zip`.)

## Passo a passo proposto pela IA (1 commit por passo)

| Passo | O que a IA propôs | Commit |
|---|---|---|
| 1 | Criar uma classe que modele o arquivo, com um atributo tipado e um getter por chave | Etapa 1 |
| 2 | Aplicar Singleton: construtor privado, atributo estático e `getInstance()` lazy | Etapa 2 |
| 3 | Ler o arquivo no construtor, separando cada linha com `split("=")` | Etapa 3 |
| 4 | Criar um `Main` que imprime todos os campos | Etapa 4 |

## O que não serviu totalmente e como ajustamos

| Proposta inicial | Por que não serviu totalmente | Ajuste e por que melhora | Commit |
|---|---|---|---|
| `split("=")` para separar chave/valor | `WorkingDirectory=` (vazio) gerava `ArrayIndexOutOfBoundsException`; o `=` final do Base64 de `WindowInfo`/`LVWindowInfo` era descartado | Separar pelo **primeiro** `=` com `indexOf` | Etapa 4 |
| `getInstance()` com `if (instancia == null)` | O enunciado fala em chamadas **simultâneas**; duas threads podiam criar duas instâncias e ler o arquivo duas vezes | Idioma *Holder*: thread-safe garantido pela JVM, continua lazy e sem `synchronized` | Etapa 5 |

## Como verificamos

Compilamos e executamos o programa após cada etapa (`javac -d out src/*.java` e `java -cp out Main`),
conferindo a saída com o que o enunciado pede.
