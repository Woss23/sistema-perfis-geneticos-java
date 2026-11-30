public class AmostraDNA {
    private int identificador;
    private String sequencia;

    public AmostraDNA(int identificador, String sequencia) {
        this.identificador = identificador;
        setSequencia(sequencia);
    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getSequencia() {
        return sequencia;
    }

    public void setSequencia(String sequencia) {
        if (sequencia != null) {
            this.sequencia = sequencia.trim().toUpperCase();
        } else {
            this.sequencia = "";
        }
    }

    // Valida a sequencia
    public boolean validar() {
        return isSequenciaValida(sequencia);
    }

    // Método auxiliar estático para validar antes de instanciar
    public static boolean isSequenciaValida(String seq) {
        if (seq == null || seq.trim().isEmpty()) {
            return false;
        }
        String s = seq.trim().toUpperCase();
        for (int i = 0; i < s.length(); i++) {
            char base = s.charAt(i);
            if (base != 'A' && base != 'C' && base != 'G' && base != 'T') {
                return false;
            }
        }
        return true;
    }

    // Array
    public int[] contarTodasBases() {
        int[] quantidadeBases = new int[4];
        for (int i = 0; i < sequencia.length(); i++) {
            char base = sequencia.charAt(i);
            switch (base) {
                case 'A':
                    quantidadeBases[0]++;
                    break;
                case 'C':
                    quantidadeBases[1]++;
                    break;
                case 'G':
                    quantidadeBases[2]++;
                    break;
                case 'T':
                    quantidadeBases[3]++;
                    break;
            }
        }
        return quantidadeBases;
    }

    public int contarBase(char base) {
        char alvo = Character.toUpperCase(base);
        int[] contagens = contarTodasBases();
        switch (alvo) {
            case 'A': return contagens[0];
            case 'C': return contagens[1];
            case 'G': return contagens[2];
            case 'T': return contagens[3];
            default: return 0;
        }
    }

    public double percentualBase(char base) {
        if (sequencia == null || sequencia.isEmpty()) {
            return 0.0;
        }
        int qtd = contarBase(base);
        return ((double) qtd / sequencia.length()) * 100.0;
    }

    public double percentualGC() {
        if (sequencia == null || sequencia.isEmpty()) {
            return 0.0;
        }
        int qtdG = contarBase('G');
        int qtdC = contarBase('C');
        return ((double) (qtdG + qtdC) / sequencia.length()) * 100.0;
    }
}