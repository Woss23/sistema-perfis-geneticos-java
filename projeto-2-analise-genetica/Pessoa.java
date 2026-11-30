public abstract class Pessoa {
    protected int codigo;
    protected String nome;
    protected int idade;
    protected String sexo;

    public Pessoa(int codigo, String nome, int idade, String sexo) {
        this.codigo = codigo;
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

    // Método abstrato 
    public abstract String getTipoCadastro();

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
               " | Nome: " + nome +
               " | Idade: " + idade +
               " | Sexo: " + sexo;
    }
}