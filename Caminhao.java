public class Caminhao {
    private String cor;
    private String modelo;
    private String ano;
    private String fabricante;

    public Caminhao(String cor, String modelo, String ano, String fabricante) {
        this.cor = cor;
        this.modelo = modelo;
        this.ano = ano;
        this.fabricante = fabricante;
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

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    @Override
    public String toString() {
        return "Caminhao da cor " + cor + ", modelo " + modelo + ", ano " + ano + ", fabricante " + fabricante + "";
    }


}


