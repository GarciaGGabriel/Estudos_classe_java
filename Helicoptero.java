public class Helicoptero {
    private String cor;
    private String modelo;
    private String ano;
    private String companiaAerea;

    public Helicoptero(String cor, String modelo, String ano, String companiaAerea) {
        this.cor = cor;
        this.modelo = modelo;
        this.ano = ano;
        this.companiaAerea = companiaAerea;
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

    public String getCompaniaAerea() {
        return companiaAerea;
    }

    public void setCompaniaAerea(String companiaAerea) {
        this.companiaAerea = companiaAerea;
    }

    @Override
    public String toString() {
        return "Helicoptero da cor=" + cor + ", modelo " + modelo + ", ano " + ano + ", da compania aerea " + companiaAerea + "";
    }

    

}


