public class Main {
    public static void main(String[] args) {
        Cat cat1 = new Cat("Барсик", 2, 4.5, "рыжий");
        Parrot parrot1 = new Parrot("Кеша", 1, 0.3, "Ара");
        Fish fish1 = new Fish("Немо", 1, 0.1, "морская");

        cat1.info();
        cat1.makeSound();
        cat1.move();

        parrot1.info();
        parrot1.makeSound();
        parrot1.move();

        fish1.info();
        fish1.makeSound();
        fish1.move();

        System.out.println("Количество созданных котов: " + Cat.getCount());
    }
}