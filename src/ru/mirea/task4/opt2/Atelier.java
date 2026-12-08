package ru.mirea.task4.opt2;

public final class Atelier {
    enum Size {
        XXS(32) { @Override String getDescription() { return "Детский размер"; } },
        XS(34), S(36), M(38), L(40);

        final int euroSize;
        Size(int euroSize) { this.euroSize = euroSize; }
        String getDescription() { return "Взрослый размер"; }
    }

    interface MenClothing { void dressMan(); }
    interface WomenClothing { void dressWomen(); }

    abstract static class Clothes {
        final Size size;
        final int price;
        final String color;

        Clothes(Size size, int price, String color) {
            this.size = size;
            this.price = price;
            this.color = color;
        }

        void print() {
            System.out.printf("%s %s (%d, %s), %d, %s%n", getClass().getSimpleName(),
                    size, size.euroSize, size.getDescription(), price, color);
        }
    }

    static final class TShirt extends Clothes implements MenClothing, WomenClothing {
        TShirt() { super(Size.XXS, 600, "белый"); }
        public void dressMan() { print(); }
        public void dressWomen() { print(); }
    }
    static final class Pants extends Clothes implements MenClothing, WomenClothing {
        Pants() { super(Size.S, 1200, "синий"); }
        public void dressMan() { print(); }
        public void dressWomen() { print(); }
    }
    static final class Skirt extends Clothes implements WomenClothing {
        Skirt() { super(Size.L, 1100, "зелёный"); }
        public void dressWomen() { print(); }
    }
    static final class Tie extends Clothes implements MenClothing {
        Tie() { super(Size.M, 400, "красный"); }
        public void dressMan() { print(); }
    }

    static void dressWomen(Clothes[] clothes) {
        for (Clothes item : clothes) if (item instanceof WomenClothing women) women.dressWomen();
    }
    static void dressMan(Clothes[] clothes) {
        for (Clothes item : clothes) if (item instanceof MenClothing men) men.dressMan();
    }

    public static void main(String[] args) {
        Clothes[] clothes = {new TShirt(), new Pants(), new Skirt(), new Tie()};
        System.out.println("Женская одежда");
        dressWomen(clothes);
        System.out.println("Мужская одежда");
        dressMan(clothes);
    }
}
