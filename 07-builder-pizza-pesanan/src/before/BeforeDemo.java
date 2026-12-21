package before;

import model.UkuranPizza;

public class BeforeDemo {
    public static void main(String[] args) {
        System.out.println("Diinginkan: extra keju ya, topping tidak");
        Pizza p = new Pizza("Rina", UkuranPizza.BESAR, "reguler", 1, false, "", null);
        System.out.println(p);
        System.out.println("Oops: argumen topping dan extraKeju tertukar, tetapi tetap compile.");
    }
}
