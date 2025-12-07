public class Principal {
    public static void main(String[] args) {
        Carro veiculo1 = new Carro("Vermelho", "Volkswagem", "1998", "QRT5658");
        Aviao veiculo2 = new Aviao("Branco", "747", "1995", "Varig");
        Bicicleta veiculo3 = new Bicicleta("Azul", "Monarc", "2023", "28");
        Barco veiculo4 = new Barco("2003", "preto", "lancha", "inalfragável 2");
        Caminhao veiculo5 = new Caminhao("Amarelo", "cacamba", "1988", "Mercedes-Benz");
        Moto veiculo6 = new Moto("Verde", "Kawazaki", "2022", "PNT8346");
        Jetski veiculo7 = new Jetski("2001", "azul-claro", "kawazaki", "Bala");
        Trem veiculo8 = new Trem("1964", "preto", "Coester", "Locomotiva");
        Helicoptero veiculo9 = new Helicoptero("Azul-marinho", "Bell 407", "1997", "Varig");
        Skate veiculo10 = new Skate("Marrom", false, "Hangloose", "Desenhado");

        
        System.out.println(veiculo1.toString());
        System.out.println(veiculo2.toString());
        System.out.println(veiculo3.toString());
        System.out.println(veiculo4.toString());
        System.out.println(veiculo5.toString());
        System.out.println(veiculo6.toString());
        System.out.println(veiculo7.toString());
        System.out.println(veiculo8.toString());
        System.out.println(veiculo9.toString());
        System.out.println(veiculo10.toString());
    }
}
