# Simulação de Monte Carlo para Estimativa da Área de um Triângulo Equilátero

## Visão Geral

Este projeto implementa uma simulação de Monte Carlo para estimar a área de um lago modelado como um triângulo equilátero de lado 2 km. O triângulo está inserido em um terreno quadrado de lado 4 km. A simulação estima a área do triângulo gerando pontos aleatórios dentro do quadrado e verificando quantos deles caem dentro do triângulo.

---

## Modelagem Geométrica

### Quadrado

O terreno quadrado é definido pelas coordenadas:

* Vértice inferior esquerdo: (0, 0)
* Vértice superior direito: (4, 4)

Área do quadrado:

[
A_{quadrado} = 4 \times 4 = 16 \ km^2
]

### Triângulo Equilátero

O triângulo equilátero possui lado de 2 km.

Altura do triângulo:

[
h = \frac{\sqrt{3}}{2} \times 2 = \sqrt{3}
]

Os vértices do triângulo são definidos como:

* A = (1, 1)
* B = (3, 1)
* C = (2, 1 + √3)

Área exata do triângulo:

[
A_{triangulo} = \frac{\sqrt{3}}{4}(2)^2 = \sqrt{3}
]

[
A_{triangulo} \approx 1,7320508076 \ km^2
]

---

## Método de Monte Carlo

O método de Monte Carlo estima a área do triângulo por meio de amostragem aleatória.

Para cada simulação:

1. Geram-se N pontos aleatórios uniformemente distribuídos dentro do quadrado.
2. Conta-se quantos desses pontos caem dentro do triângulo.
3. A área é estimada pela fórmula:

[
A_{estimada} =
\frac{\text{Pontos Dentro do Triângulo}}{\text{Total de Pontos}}
\times
A_{quadrado}
]

---

## Teste de Pertencimento ao Triângulo

Para determinar se um ponto pertence ao triângulo, o algoritmo utiliza o método do sinal do produto vetorial.

Para um ponto P e os vértices A, B e C:

1. Calcula-se a orientação de P em relação a cada lado do triângulo.
2. Se todas as orientações possuírem o mesmo sinal (todas positivas ou todas negativas), o ponto está dentro do triângulo.
3. Caso contrário, o ponto está fora do triângulo.

Esse método é eficiente e adequado para simulações de Monte Carlo com grande quantidade de pontos.

---

## Algoritmo

1. Definir as coordenadas do quadrado e do triângulo.

2. Inicializar o gerador de números aleatórios com uma semente específica.

3. Gerar N pontos aleatórios dentro do quadrado.

4. Para cada ponto:

   * Verificar se ele está dentro do triângulo.
   * Caso esteja, incrementar o contador de pontos internos.

5. Estimar a área do triângulo utilizando a fórmula de Monte Carlo.

6. Repetir a simulação 30 vezes utilizando as sementes:

   s, s+1, s+2, ..., s+29

7. Calcular:

   * A média das áreas estimadas.
   * O erro absoluto médio.

8. Repetir o experimento para:

   * N = 100
   * N = 1.000
   * N = 10.000
   * N = 100.000

9. Comparar os resultados obtidos com a área exata.

---

## Configuração Experimental

Semente inicial:

```text
12345
```

Sementes utilizadas em cada experimento:

```text
12345, 12346, ..., 12374
```

Quantidade de simulações para cada valor de N:

```text
30
```

Tamanhos de amostra avaliados:

```text
100
1000
10000
100000
```

---

## Tabela de Resultados

| N       |        Área Média Estimada | Área Exata |        Erro Absoluto Médio | Semente Inicial |
| ------- | -------------------------: | ---------: | -------------------------: | --------------: |
| 100     | (obtido experimentalmente) | 1,73205081 | (obtido experimentalmente) |           12345 |
| 1.000   | (obtido experimentalmente) | 1,73205081 | (obtido experimentalmente) |           12345 |
| 10.000  | (obtido experimentalmente) | 1,73205081 | (obtido experimentalmente) |           12345 |
| 100.000 | (obtido experimentalmente) | 1,73205081 | (obtido experimentalmente) |           12345 |

---

## Análise do Erro

À medida que o número de pontos amostrados aumenta, a estimativa produzida pelo método de Monte Carlo torna-se mais precisa. A proporção de pontos que caem dentro do triângulo converge para a probabilidade real associada à sua área. Consequentemente, o erro absoluto médio diminui conforme N cresce. Amostras pequenas apresentam maior variabilidade nos resultados, enquanto amostras maiores produzem estimativas mais próximas da área exata. A taxa de convergência do método de Monte Carlo é aproximadamente proporcional a:

[
\frac{1}{\sqrt{N}}
]

Portanto, para aumentar significativamente a precisão da estimativa, é necessário aumentar consideravelmente o número de pontos gerados.
