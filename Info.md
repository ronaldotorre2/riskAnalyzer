# Teste

Deve criar uma solução que receba dados de score e o salário de uma pessoa, calcular o risco de não pagamento em 3 cenários:

1. Caso a pessoa tenha alguma dívida, se sim deve informar o valor que deve comprometer no salário.

2. Caso a pessoa não tenha dividas, mas que está solicitando um empréstimo, deve informar o valor do mesmo.

3. Caso a pessoa não tenha divida, mas que com empréstimo mensal e ocorra a demissão.

---

Construir um modelo de análise de risco simplificado. Para isso, usaremos uma lógica de Probabilidade de Inadimplência (PD - Probability of Default).Em finanças, o risco é geralmente uma composição do histórico (Score) e da capacidade de pagamento (Comprometimento de Renda).A Lógica do CálculoPara os três cenários, utilizaremos uma base de cálculo onde:Score: Quanto maior, menor o risco.Índice de Endividamento: Calculado como $\frac{\text{Dívida}}{\text{Salário}}$.Fatores de Estresse: A demissão atua como um multiplicador de risco severo, pois a fonte primária de renda desaparece.


## Explicação dos Cenários.

Cenário Lógico Aplicada 
1. Com Dívida O risco sobe proporcionalmente ao quanto da renda já está "Comprometida" a compromissos mensais.
2. EmpréstimoAvalia se a entrada de uma nova parcela (simulamos 25% da renda) empurra o cliente para a insolvência.
3. DemissãoEm modelos bancários, a perda de renda principal joga o risco para o patamar máximo, independente do score anterior.