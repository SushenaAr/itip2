abstract class Animal {
    protected String name;
    protected int age;
    protected double weight;

    // Конструкторы
    public Animal() {
        this.name = "Неизвестно";
        this.age = 0;
        this.weight = 0.0;
    }

    public Animal(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    // Абстрактные методы (обязательны для потомков)
    public abstract void makeSound();
    public abstract void move();

    // Геттеры и сеттеры
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public void info() {
        System.out.println("Имя: " + name + ", Возраст: " + age + ", Вес: " + weight);
    }
}