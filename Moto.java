public class Moto {
    private String cor;
    private String marca;
    private String ano;
    private String placa;

    public Moto(String cor, String marca, String ano, String placa) {
        this.cor = cor;
        this.marca = marca;
        this.ano = ano;
        this.placa = placa;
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

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    @Override
    public String toString() {
        return "Moto cor " + cor + ", marca " + marca + ", ano " + ano + ", placa " + placa + "";
    }

}


