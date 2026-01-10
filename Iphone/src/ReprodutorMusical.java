public class ReprodutorMusical extends Iphone{
    private String formatoAudio;
    private int duracaoBateria;

    public ReprodutorMusical(String model, String color, int storageCapacity, String formatoAudio, int duracaoBateria) {
        super(model, color, storageCapacity);
        this.formatoAudio = formatoAudio;
        this.duracaoBateria = duracaoBateria;
    }

    public String getFormatoAudio() {
        return formatoAudio;
    }

    public int getDuracaoBateria() {
        return duracaoBateria;
    }

    @Override
    public String toString() {
        return "ReprodutorMusical{" +
                "model='" + getModel() + '\'' +
                ", color='" + getColor() + '\'' +
                ", storageCapacity=" + getStorageCapacity() + "GB" +
                ", formatoAudio='" + formatoAudio + '\'' +
                ", duracaoBateria=" + duracaoBateria + " horas" +
                '}';
    }
}
