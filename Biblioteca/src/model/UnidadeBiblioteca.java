package model;

public class UnidadeBiblioteca {
    private String cnpj;
    private String nomeUnidade;
    private Endereco endereco;
    private String responsavelLocal;

    public UnidadeBiblioteca(String cnpj, String nomeUnidade, Endereco endereco, String responsavelLocal) {
        this.cnpj = cnpj;
        this.nomeUnidade = nomeUnidade;
        this.endereco = endereco;
        this.responsavelLocal = responsavelLocal;
    }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getNomeUnidade() { return nomeUnidade; }
    public void setNomeUnidade(String nomeUnidade) { this.nomeUnidade = nomeUnidade; }

    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    public String getResponsavelLocal() { return responsavelLocal; }
    public void setResponsavelLocal(String responsavelLocal) { this.responsavelLocal = responsavelLocal; }

    @Override
    public String toString() {
        return nomeUnidade + " (CNPJ: " + cnpj + ") - Responsável: " + responsavelLocal;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        UnidadeBiblioteca unidade = (UnidadeBiblioteca) obj;
        return cnpj != null ? cnpj.equals(unidade.cnpj) : unidade.cnpj == null;
    }

    @Override
    public int hashCode() {
        return cnpj != null ? cnpj.hashCode() : 0;
    }
}
