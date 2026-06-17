# Simulação de Monte Carlo para Estimativa da Área de um Triângulo Equilátero

## Visão Geral

Este projeto implementa o método de Monte Carlo para estimar a área de um triângulo equilátero de lado 2, inscrito em um quadrado de lado 4.

A estimativa é obtida por meio da geração de pontos aleatórios uniformemente distribuídos dentro do quadrado. A proporção de pontos que pertencem ao triângulo é utilizada para calcular sua área aproximada.

Para reduzir a influência da aleatoriedade, o programa executa **30 simulações independentes** para cada quantidade de pontos amostrados e calcula a média das áreas estimadas e do erro absoluto.

---

# Modelagem Geométrica

## Quadrado

O quadrado utilizado na simulação possui:

- Vértice inferior esquerdo: (0,0)
- Vértice superior direito: (4,4)

Área do quadrado:

```
Aquadrado = 4 × 4 = 16
```

---

## Triângulo Equilátero

O triângulo possui lado igual a 2.

Sua altura é dada por:

```
h = (√3 / 2) × 2 = √3
```

Os vértices utilizados no código são:

```
A = (0,0)
B = (2,0)
C = (1,√3)
```

Área exata:

```
Atriângulo = (√3 / 4) × 2² = √3
```

Valor numérico:

```
Atriângulo ≈ 1,7320508076
```

---

# Método de Monte Carlo

Para uma simulação com **N** pontos:

1. São gerados N pontos aleatórios dentro do quadrado.
2. Cada ponto é testado para verificar se pertence ao triângulo.
3. Conta-se a quantidade de pontos internos.
4. A área é estimada por:

```
Área Estimada =
(Pontos dentro do triângulo / Total de pontos) × Área do quadrado
```

---

# Verificação de Pertencimento ao Triângulo

Para determinar se um ponto pertence ao triângulo, o programa utiliza o sinal da equação das retas que formam seus lados.

Para cada ponto:

1. Calcula-se sua posição em relação aos três lados do triângulo.
2. Se os três resultados possuem o mesmo sinal, o ponto pertence ao triângulo.
3. Caso contrário, o ponto está fora.

Esse método possui baixo custo computacional e é bastante utilizado em algoritmos geométricos.

---

# Algoritmo

Para cada quantidade de pontos (**N**):

1. Inicializa-se o gerador de números aleatórios com uma semente.
2. Executam-se **30 simulações independentes**, utilizando sementes consecutivas.
3. Em cada simulação:

   - Geram-se N pontos aleatórios no quadrado;
   - Conta-se quantos pertencem ao triângulo;
   - Calcula-se a área estimada.

4. Após as 30 execuções, calcula-se:

   - Média das áreas estimadas;
   - Erro absoluto médio em relação à área exata.

5. Os resultados são apresentados em formato de tabela.

---

# Configuração Experimental

Semente inicial:

```
17
```

Sementes utilizadas:

```
17
18
19
...
46
```

Número de simulações por experimento:

```
30
```

Quantidade de pontos utilizada:

```
100
1000
10000
100000
```

---

# Estrutura do Programa

O programa está organizado nas seguintes funções:

### `lineEquation()`

Calcula o sinal da equação da reta formada por dois vértices do triângulo.

---

### `isInsideTriangle()`

Determina se um ponto pertence ao interior do triângulo utilizando o sinal das três retas.

---

### `monteCarloSimulation()`

Executa uma única simulação de Monte Carlo.

Recebe:

- quantidade de pontos;
- semente do gerador de números aleatórios.

Retorna:

- área estimada do triângulo.

---

### `runExperiment()`

Executa 30 simulações utilizando sementes consecutivas.

Calcula:

- média das áreas estimadas;
- média do erro absoluto.

---

### `SimulationResult`

Classe responsável por armazenar:

- área média estimada;
- erro absoluto médio.

---

# Tabela de Resultados

| N | Área Média Estimada | Área Exata | Erro Absoluto Médio | Semente Inicial |
|---:|--------------------:|-----------:|--------------------:|----------------:|
| 100 | (obtido experimentalmente) | 1,73205081 | (obtido experimentalmente) | 17 |
| 1.000 | (obtido experimentalmente) | 1,73205081 | (obtido experimentalmente) | 17 |
| 10.000 | (obtido experimentalmente) | 1,73205081 | (obtido experimentalmente) | 17 |
| 100.000 | (obtido experimentalmente) | 1,73205081 | (obtido experimentalmente) | 17 |

---

# Análise dos Resultados

À medida que o número de pontos aumenta, a estimativa da área torna-se mais precisa.

Isso ocorre porque a proporção de pontos que pertencem ao triângulo converge para a probabilidade real de um ponto aleatório do quadrado estar em seu interior.

Como consequência:

- a média das áreas estimadas aproxima-se da área exata;
- o erro absoluto médio tende a diminuir;
- a variabilidade entre as simulações também diminui.

A taxa de convergência do método de Monte Carlo é aproximadamente proporcional a:

```
1 / √N
```

Assim, para obter estimativas significativamente mais precisas, é necessário aumentar consideravelmente o número de pontos amostrados.