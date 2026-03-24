# Comparativo Java x Kotlin - NotaFiscal

## 1. Implementação

- Java
  - Classe `NotaFiscal` com getters/setters e construtor.
  - `NotaFiscalService` com `StringBuilder`, `for` loops e `if` para montagem de strings.
  - Estrutura ordenada e explícita.

- Kotlin
  - `data class NotaFiscal` e `NotaFiscalService` com `joinToString`.
  - Código mais conciso, sem boilerplate de getters/setters.
  - Uso `when` para separar 1, 2 e 3+ itens.

## 2. Funcionalidades implementadas

- Parte A: `formatarIds`:
  - lista vazia -> `""`
  - 1 item -> `"1"`
  - 2 itens -> `"1 e 2"`
  - 3+ itens -> `"1, 2 e 3"`

- Parte B: `filtrarPorValorMinimo`:
  - retorna notas com `valor >= valorMinimo`.

- Parte C: `formatarNomeValor`:
  - `"Cliente - R$ valor"` + separadores `, ` e ` e `.

## 3. Testes

Arquivo `app/src/test/java/com/example/atividades/NotaFiscalServiceTest.kt`:

- valida comportamento dos dois serviços (Java + Kotlin)
- inclui cenários vazios, 1 nota, 2 notas, 3 notas e filtro
- benchmark rápido (20k itens) para capturar tempo relativo

## 4. Desempenho

- No mesmo ambiente JVM, Java e Kotlin compilam para bytecode similar.
- Benchmark de micro (em `println`) mostra tempos próximos; latência depende do runtime.
- Em Android, Kotlin pode acrescentar overhead inicial de classes, mas também permite otimizações com `inline`, `kotlinx` etc.

## 5. Legibilidade e produtividade

- Kotlin: menos linhas, construção funcional (`map`, `filter`, `joinToString`), `data class` automático.
- Java: mais verboso, mas padrão prevalente e aprendizado tradicional.

## 6. Manutenção

- Kotlin reduz bugs de null com tipos não-nulos por padrão.
- Java requer atenção extra para `null` manualmente.
- Em ambos, lógica central está simples e testável.

## 7. Vantagens e desvantagens (prática)

**Java**
- + Grande base de código e bibliotecas.
- + Conhecimento comum em equipes legadas.
- - Mais boilerplate e mais propensão a erros de null sem anotações.

**Kotlin**
- + Sintaxe concisa, `data class`, `null-safety`, extensão de funções.
- + Melhor expressividade para collections e DSLs.
- - Curva de aprendizado leve para equipes sem experiência.
- - (Em alguns momentos) compilação ligeiramente mais lenta do que Java no build.
