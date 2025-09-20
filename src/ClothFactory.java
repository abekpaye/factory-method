public abstract class ClothFactory {
    public abstract Cloth createCloth();

    public void deliverCloth() {
        Cloth cloth = createCloth();
        System.out.print("Delivering cloth: ");
        cloth.displayInfo();
    }
}
