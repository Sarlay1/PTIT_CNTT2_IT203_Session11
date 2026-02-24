interface IMixable {
    void mix(); // Mô tả hành động pha chế đồ uống
}

abstract class Drink {
    protected int id;
    protected String name;
    protected double price;

    public Drink(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract double calculatePrice();

    public void displayInfo() {
        System.out.println("Mã: " + id);
        System.out.println("Tên: " + name);
        System.out.println("Giá gốc: " + price);
    }
}
class Coffee extends Drink {
    private boolean hasMilk;

    public Coffee(int id, String name, double price, boolean hasMilk) {
        super(id, name, price);
        this.hasMilk = hasMilk;
    }

    @Override
    public double calculatePrice() {
        if (hasMilk) {
            return price + 5000;
        } else {
            return price;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        if (hasMilk) {
            System.out.println("Loại: Có sữa");
        } else {
            System.out.println("Loại: Đen đá");
        }
    }
}
class FruitJuice extends Drink implements IMixable {
    private int discountPercent;
    public FruitJuice(int id, String name, double price, int discount) {
        super(id, name, price);
        this.discountPercent = discount;
    }
    @Override
    public double calculatePrice() {
        return price - (price * discountPercent / 100.0);
    }
    @Override
    public void mix() {
        System.out.println("Đang ép trái cây");
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Giảm giá " + discountPercent + "%");
    }
}
public class Main {
    public static void main(String[] args) {
        Drink[] drinks = new Drink[3];

        drinks[0] = new Coffee(1, "Bạc sỉu", 30000, true);
        drinks[1] = new FruitJuice(2, "Nước cam", 40000, 10);
        drinks[2] = null;

        for (int i = 0; i < drinks.length; i++) {
            if (drinks[i] != null) {
                drinks[i].displayInfo();
                System.out.println("Thành tiền: " + drinks[i].calculatePrice());

                if (drinks[i] instanceof IMixable) {
                    ((IMixable) drinks[i]).mix();
                }
                System.out.println("----------------------");
            }
        }
    }
}