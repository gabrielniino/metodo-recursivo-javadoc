# Relato do Código

O código implementa um programa que:

-   Lê 5 números inteiros do usuário
-   Calcula estatísticas sobre esses números
-   Exibe os resultados das estatísticas

## Funcionamento dos Métodos

-   **Método `z()`**: Lê recursivamente os números do usuário e preenche
    o array
-   **Método `y()`**: Analisa recursivamente o array e calcula:
    -   Menor valor encontrado
    -   Quantidade de números positivos
    -   Quantidade de números negativos/zero
-   **Método `x()`**: Imprime recursivamente os resultados

## Teste de Mesa

Simulando a execução com os valores da entrada: `3, -1, 7, 0, -5`

### Execução do método `z()`:

    z(a, 0, s): a[0] = 3
    z(a, 1, s): a[1] = -1
    z(a, 2, s): a[2] = 7
    z(a, 3, s): a[3] = 0
    z(a, 4, s): a[4] = -5

Array `a` após leitura: `[3, -1, 7, 0, -5]`

### Inicialização do array `b`:

Array `b` inicial: `[3, 0, 0]` (menor=3, positivos=0, negativos/zero=0)

### Execução do método `y()`:

    c=0: a[0]=3 > 0 → b[1]++ → b=[3, 1, 0]
    c=1: a[1]=-1 ≤ 0 → b[2]++ → a[1]<b[0] → b[0]=-1 → b=[-1, 1, 1]
    c=2: a[2]=7 > 0 → b[1]++ → b=[-1, 2, 1]
    c=3: a[3]=0 ≤ 0 → b[2]++ → b=[-1, 2, 2]
    c=4: a[4]=-5 ≤ 0 → b[2]++ → a[4]<b[0] → b[0]=-5 → b=[-5, 2, 3]

Array `b` final: `[-5, 2, 3]`

### Execução do método `x()` (impressão):

    -5
    2
    3

## Interpretação da Saída

-   `-5`: Menor valor encontrado no array
-   `2`: Quantidade de números positivos (`3` e `7`)
-   `3`: Quantidade de números negativos/zero (`-1`, `0`, `-5`)

------------------------------------------------------------------------
