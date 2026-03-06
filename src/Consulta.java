public class Consulta {

    private String nome;
    private String cpf;
    private String telefone;
    private int idade;
    private String data;
    private boolean jaEraPaciente;
    private boolean consultaRealizada;
    private String observacoes;

    public Consulta(String nome, String cpf, String telefone, int idade, String data, boolean jaEraPaciente) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.idade = idade;
        this.data = data;
        this.jaEraPaciente = jaEraPaciente;
        this.consultaRealizada = false; 
        this.observacoes = ""; 
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public boolean isJaEraPaciente() {
        return jaEraPaciente;
    }

    public void setJaEraPaciente(boolean jaEraPaciente) {
        this.jaEraPaciente = jaEraPaciente;
    }

    public boolean isConsultaRealizada() {
        return consultaRealizada;
    }

    public void setConsultaRealizada(boolean consultaRealizada) {
        this.consultaRealizada = consultaRealizada;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        // Evita null
        if (observacoes == null) {
            this.observacoes = "";
        } else {
            this.observacoes = observacoes;
        }
    }
}

