public class Ninja {
    private String nome;
    private int idade;
    private String vila;

    public Ninja() {
    }

    public Ninja(int idade, String nome, String vila) {
        this.idade = idade;
        this.nome = nome;
        this.vila = vila;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getVila() {
        return vila;
    }

    public void setVila(String vila) {
        this.vila = vila;
    }

    @Override
    public String toString() {
        return "\nNinja{" +
                "idade=" + idade +
                ", nome='" + nome + '\'' +
                ", vila='" + vila + '\'' +
                '}';
    }
}
