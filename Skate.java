public class Skate {
    private String cor;
    private String shape;
    private String marca;
    private boolean jaQuebrou;

    public Skate(String cor, boolean jaQuebrou, String marca, String shape) {
        this.cor = cor;
        this.jaQuebrou = jaQuebrou;
        this.marca = marca;
        this.shape = shape;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getShape() {
        return shape;
    }

    public void setShape(String shape) {
        this.shape = shape;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isJaQuebrou() {
        return jaQuebrou;
    }

    public void setJaQuebrou(boolean jaQuebrou) {
        this.jaQuebrou = jaQuebrou;
    }

    @Override
    public String toString() {
        return "Skate da cor " + cor + ", shape " + shape + ", marca " + marca + " e se  ja quebrou: " + jaQuebrou + "";
    }

}
