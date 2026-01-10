public class App {
    public static void main(String[] args) {
        NavegadorInternet navegador = new NavegadorInternet("iPhone 13", "Preto", 128, "WiFi", true);
        AparelhoTelefonico aparelhoTelefonico = new AparelhoTelefonico("iPhone 12", "Branco", 64, "Voz sobre LTE", true);
        ReprodutorMusical reprodutorMusical = new ReprodutorMusical("iPhone SE", "Vermelho", 256, "MP3", 20);
        
        Iphone iphoneBasico = new Iphone("iPhone 11", "Azul", 128);
        
        System.out.println(iphoneBasico.toString());
        System.out.println(navegador.toString());
        System.out.println(aparelhoTelefonico.toString());
        System.out.println(reprodutorMusical.toString());
        System.out.println(iphoneBasico.getModel());
        System.out.println(navegador.getTipoConexao());
        System.out.println(aparelhoTelefonico.isPossuiCorreioVoz());
        System.out.println(reprodutorMusical.getDuracaoBateria());
        System.out.println(iphoneBasico.getColor());
    }
}
