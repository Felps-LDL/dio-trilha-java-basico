public class Iphone {
    private String model;
    private String color;
    private int storageCapacity;

    public Iphone(String model, String color, int storageCapacity) {
        this.model = model;
        this.color = color;
        this.storageCapacity = storageCapacity;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    @Override
    public String toString() {
        return "Iphone{" +
                "model='" + model + '\'' +
                ", color='" + color + '\'' +
                ", storageCapacity=" + storageCapacity +
                "GB}";
    }
}