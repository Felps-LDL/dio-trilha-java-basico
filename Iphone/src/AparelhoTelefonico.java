public class AparelhoTelefonico extends Iphone {
    private String tipoChamada;
    private boolean possuiCorreioVoz;

    public AparelhoTelefonico(String model, String color, int storageCapacity, String tipoChamada, boolean possuiCorreioVoz) {
        super(model, color, storageCapacity);
        this.tipoChamada = tipoChamada;
        this.possuiCorreioVoz = possuiCorreioVoz;
    }

    public String getTipoChamada() {
        return tipoChamada;
    }

    public boolean isPossuiCorreioVoz() {
        return possuiCorreioVoz;
    }

    @Override
    public String toString() {
        return "AparelhoTelefonico{" +
                "model='" + getModel() + '\'' +
                ", color='" + getColor() + '\'' +
                ", storageCapacity=" + getStorageCapacity() + "GB" +
                ", tipoChamada='" + tipoChamada + '\'' +
                ", possuiCorreioVoz=" + possuiCorreioVoz +
                '}';
    }
    
}
