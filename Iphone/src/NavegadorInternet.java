public class NavegadorInternet extends Iphone {
    private String tipoConexao;
    private boolean possuiModoOffline;

    public NavegadorInternet(String model, String color, int storageCapacity, String tipoConexao, boolean possuiModoOffline) {
        super(model, color, storageCapacity);
        this.tipoConexao = tipoConexao;
        this.possuiModoOffline = possuiModoOffline;
    }

    public String getTipoConexao() {
        return tipoConexao;
    }

    public boolean isPossuiModoOffline() {
        return possuiModoOffline;
    }

    @Override
    public String toString() {
        return "NavegadorInternet{" +
                "model='" + getModel() + '\'' +
                ", color='" + getColor() + '\'' +
                ", storageCapacity=" + getStorageCapacity() + "GB" +
                ", tipoConexao='" + tipoConexao + '\'' +
                ", possuiModoOffline=" + possuiModoOffline +
                '}';
    }
}