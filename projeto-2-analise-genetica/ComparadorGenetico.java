public class ComparadorGenetico {

    public static double calcularSimilaridade(AmostraDNA dna1, AmostraDNA dna2) {
        if (dna1 == null || dna2 == null) {
            return -1.0;
        }

        String s1 = dna1.getSequencia();
        String s2 = dna2.getSequencia();

        // Regra do enunciado: sequências comparadas devem possuir o mesmo comprimento
        if (s1.length() != s2.length() || s1.isEmpty()) {
            return -1.0;
        }

        int posicoesIguais = 0;
        int totalPosicoes = s1.length();

        for (int i = 0; i < totalPosicoes; i++) {
            if (s1.charAt(i) == s2.charAt(i)) {
                posicoesIguais++;
            }
        }

        return ((double) posicoesIguais / totalPosicoes) * 100.0;
    }

    public static String classificar(double similaridade) {
        if (similaridade < 0) {
            return "Comparação inválida (comprimentos diferentes)";
        } else if (similaridade < 40.0) {
            return "baixa similaridade";
        } else if (similaridade < 70.0) {
            return "similaridade moderada";
        } else if (similaridade < 85.0) {
            return "alta similaridade";
        } else {
            return "similaridade muito alta";
        }
    }

    public static Paciente encontrarMaisSemelhante(Paciente referencia, Paciente[] pacientes, int quantidade) {
        if (referencia == null || pacientes == null || quantidade <= 1) {
            return null;
        }

        Paciente maisSemelhante = null;
        double maiorSimilaridade = -1.0;

        for (int i = 0; i < quantidade; i++) {
            Paciente atual = pacientes[i];

            // Ignora o próprio paciente de referência
            if (atual.getCodigo() == referencia.getCodigo()) {
                continue;
            }

            double sim = calcularSimilaridade(referencia.getAmostraDNA(), atual.getAmostraDNA());

            // Considera apenas comparações válidas, que estão com mesmotamanho de DNA
            if (sim >= 0 && sim > maiorSimilaridade) {
                maiorSimilaridade = sim;
                maisSemelhante = atual;
            }
        }

        return maisSemelhante;
    }
}