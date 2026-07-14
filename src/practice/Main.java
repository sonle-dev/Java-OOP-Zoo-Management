package practice;

import java.util.Scanner;

class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void showInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public void makeSound() {
        System.out.println("Some animal sound");
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void eat(String food) {
        System.out.println(name + " is eating " + food + ".");
    }
}

class Mammal extends Animal {
    protected boolean hasFur;

    public Mammal(String name, int age, boolean hasFur) {
        super(name, age);
        this.hasFur = hasFur;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Has fur: " + hasFur);
    }
}

class Dog extends Mammal {
    public Dog(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof Woof!");
    }

    public void fetchBall() {
        System.out.println(name + " is fetching the ball.");
    }
}

class Cat extends Mammal {
    public Cat(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow Meow!");
    }

    public void climbTree() {
        System.out.println(name + " is climbing a tree.");
    }
}

class Elephant extends Mammal {
    public Elephant(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Pawooooo!");
    }

    public void sprayWater() {
        System.out.println(name + " is spraying water!");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Dog dog = new Dog("Buddy", 3, true);
        Cat cat = new Cat("Mimi", 2, true);
        Elephant elephant = new Elephant("Dumbo", 10, false);

        Animal[] zoo = { dog, cat, elephant };

        int choice;
        do {
            System.out.println("===== ZOO MANAGEMENT MENU =====");
            System.out.println("1. Tạo đối tượng và hiển thị thông tin (Kế thừa + super)");
            System.out.println("2. Kiểm tra Overriding: gọi makeSound() của từng con vật");
            System.out.println("3. Kiểm tra Overloading: gọi eat() và eat(String)");
            System.out.println("4. Kiểm tra đa hình runtime (Animal array)");
            System.out.println("5. Gọi phương thức đặc trưng của từng loài");
            System.out.println("0. Thoát");
            System.out.println("===============================");
            System.out.print("Chọn chức năng: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                choice = -1;
                scanner.next();
            }
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.println("--- THÔNG TIN CÁC ĐỘNG VẬT ---");
                    dog.showInfo();
                    cat.showInfo();
                    elephant.showInfo();
                    break;

                case 2:
                    System.out.println("--- OVERRIDING: makeSound() ---");
                    dog.makeSound();
                    cat.makeSound();
                    elephant.makeSound();
                    break;

                case 3:
                    System.out.println("--- OVERLOADING: eat() ---");
                    dog.eat();
                    dog.eat("meat");
                    cat.eat("fish");
                    elephant.eat();
                    break;

                case 4:
                    System.out.println("--- POLYMORPHISM RUNTIME ---");
                    for (Animal animal : zoo) {
                        animal.makeSound();
                    }
                    break;

                case 5:
                    System.out.println("--- PHƯƠNG THỨC RIÊNG CỦA TỪNG LOÀI ---");
                    for (Animal animal : zoo) {
                        if (animal instanceof Dog) {
                            ((Dog) animal).fetchBall();
                        } else if (animal instanceof Cat) {
                            ((Cat) animal).climbTree();
                        } else if (animal instanceof Elephant) {
                            ((Elephant) animal).sprayWater();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Thoát chương trình...");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
            System.out.println();
        } while (choice != 0);

        scanner.close();
    }
}