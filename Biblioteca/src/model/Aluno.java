package model;

public class Aluno {
    private String ra;
    private String nomeCompleto;
    private String curso;
    private String telefone;
    private String emailInstitucional;
    private Endereco endereco;

    public Aluno(String ra, String nomeCompleto, String curso, String telefone, 
                String emailInstitucional, Endereco endereco) {
        this.ra = ra;
        this.nomeCompleto = nomeCompleto;
        this.curso = curso;
        this.telefone = telefone;
        this.emailInstitucional = emailInstitucional;
        this.endereco = endereco;
    }

    public String getRa() { return ra; }
    public void setRa(String ra) { this.ra = ra; }

    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmailInstitucional() { return emailInstitucional; }
    public void setEmailInstitucional(String emailInstitucional) { 
        this.emailInstitucional = emailInstitucional; 
    }

    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    @Override
    public String toString() {
        return nomeCompleto + " (RA: " + ra + ") - " + curso;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Aluno aluno = (Aluno) obj;
        return ra != null ? ra.equals(aluno.ra) : aluno.ra == null;
    }

    @Override
    public int hashCode() {
        return ra != null ? ra.hashCode() : 0;
    }
}
