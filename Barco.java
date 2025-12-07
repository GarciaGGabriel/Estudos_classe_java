public class Barco {
    private String cor;
    private String modelo;
    private String ano;
    private String nome;

    public Barco(String ano, String cor, String modelo, String nome) {
        this.ano = ano;
        this.cor = cor;
        this.modelo = modelo;
        this.nome = nome;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Barco da cor " + cor + ", modelo " + modelo + ", ano " + ano + ", e nome " + nome + "";
    }

    

}
