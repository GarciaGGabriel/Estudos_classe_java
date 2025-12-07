
public class Bicicleta{
    private String cor;
    private String marca;
    private String ano;
    private String tamanhoAro;

    public Bicicleta(String cor, String marca, String ano, String tamanhoAro) {
        this.cor = cor;
        this.marca = marca;
        this.ano = ano;
        this.tamanhoAro = tamanhoAro;
    }
    
    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public String getTamanhoAro() {
        return tamanhoAro;
    }

    public void setTamanhoAro(String tamanhoAro) {
        this.tamanhoAro = tamanhoAro;
    }

    @Override
    public String toString() {
        return "Bicicleta da marca " + marca + ", cor " + cor + ", ano " + ano + " e de Aro tamanho " + tamanhoAro + "";
    }
}
