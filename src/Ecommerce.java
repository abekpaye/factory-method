public class Ecommerce {
    public static void main(String[] args) {
        ClothFactory tshirtFactory = new TshirtFactory();
        ClothFactory jeansFactory = new JeansFactory();

        tshirtFactory.deliverCloth();
        jeansFactory.deliverCloth();

    }
}