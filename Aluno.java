public class Aluno {
    private int rgm;
    private String nome;
    private float mensalidade;
    private int anoNascimento;
    
    // Construtor padrão
    public Aluno() {
        this.rgm = 0;
        this.nome = "";
        this.mensalidade = 0.0f;
        this.anoNascimento = 0;
    }
    
    // Construtor com parâmetros
    public Aluno(int rgm, String nome, float mensalidade, int anoNascimento) {
        this.rgm = rgm;
        this.nome = nome;
        this.mensalidade = mensalidade;
        this.anoNascimento = anoNascimento;
    }
    
    // Getters e Setters
    public int getRgm() {
        return rgm;
    }
    
    public void setRgm(int rgm) {
        this.rgm = rgm;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public float getMensalidade() {
        return mensalidade;
    }
    
    public void setMensalidade(float mensalidade) {
        this.mensalidade = mensalidade;
    }
    
    public int getAnoNascimento() {
        return anoNascimento;
    }
    
    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }
    
    public void exibirDados() {
        System.out.println("\n=== DADOS DO ALUNO ===");
        System.out.println("RGM: " + rgm);
        System.out.println("Nome: " + nome);
        System.out.println("Mensalidade: R$ " + String.format("%.2f", mensalidade));
        System.out.println("Ano de Nascimento: " + anoNascimento);
        System.out.println("=====================\n");
    }
}