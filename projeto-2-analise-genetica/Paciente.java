public class Paciente extends Pessoa {
    private AmostraDNA amostraDNA;

    public Paciente(int codigo, String nome, int idade, String sexo, String sequenciaDNA) {
        super(codigo, nome, idade, sexo);
        // Composição 1:1 -> A AmostraDNA nasce junto com o Paciente usando seu código como identificador
        this.amostraDNA = new AmostraDNA(codigo, sequenciaDNA);
    }

    public AmostraDNA getAmostraDNA() {
        return amostraDNA;
    }

    public void setAmostraDNA(AmostraDNA amostraDNA) {
        this.amostraDNA = amostraDNA;
    }

    @Override
    public String getTipoCadastro() {
        return "Paciente";
    }

    @Override
    public String toString() {
        return super.toString() + "\nDNA: " + amostraDNA.getSequencia();
    }
}