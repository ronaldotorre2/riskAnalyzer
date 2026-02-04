import java.util.Scanner;


/**
 * Analisador de risco de crédito simplificado.
 * 
 * Autor: Ronaldo Torre
 */
public class RiskAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        System.out.println("----------------------------------------------");
        System.out.println("--- Sistema de Análise de Risco de Crédito ---");
        System.out.println("----------------------------------------------");
        
        System.out.print("Digite o Score (0 a 1000): ");
        int score = sc.nextInt();
        
        System.out.print("Digite o Salário Mensal (R$): ");
        double wage = sc.nextDouble();

        System.out.println("\n=== RESULTADOS DA ANÁLISE ===");
        
        // Cenário 1: Possui dívida mensal (ex: 30% do salário)
        double existingDebt = wage * 0.3;
        displayRisk("1. Com Dívida Mensal (30% da renda)", calcRisk(score, wage, existingDebt, false));

        // Cenário 2: Sem dívida, mas solicitando novo empréstimo (parcela estimada)
        double loanInstallment = wage * 0.25;
        displayRisk("2. Solicitando Empréstimo (sem dívidas prévias)", calcRisk(score, wage, loanInstallment, false));

        // Cenário 3: Com Demissão (Risco Crítico)
        displayRisk("3. Cenário de Demissão", calcRisk(score, wage, existingDebt, true));

        sc.close();
        
        System.out.println();
        System.out.println("----------------------------------------------");
    }

    /**
     * Calcula o risco de 0 a 100%
     */
    public static double calcRisk(int score, double wage, double debt, boolean fired) {
        if (fired) return 95.0; // Risco quase imediato

        // Fator Score: Inverte o score (score alto = fator baixo)
        double fatorScore = (1000.0 - score) / 10.0; 

        // Fator Endividamento: Relação Dívida/Salário
        double commitment = (debt / wage) * 100;

        // O risco é uma média ponderada (exemplo: 40% score, 60% comprometimento)
        double finalRisk = (fatorScore * 0.4) + (commitment * 0.6);

        return Math.min(finalRisk, 100.0); // Limita a 100%
    }

    public static void displayRisk(String scenario, double risk) {
        String classification;

        if (risk < 20) classification = "Baixo";
        else if (risk < 50) classification = "Moderado";
        else if (risk < 80) classification = "Alto";
        else classification = "Crítico";

        System.out.printf("%s: %.2f%% de Risco [%s]%n", scenario, risk, classification);
    }

}