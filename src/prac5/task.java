package prac5;

import java.util.Arrays;

public class task {
    public static void main(String[] args) {
        Animal[] animals = {
            new Cat("Мурка", 3),
            new Dog("Бобик", 5),
            new Cat("Барсик", 1)
        };

        for (Animal animal : animals) {
            System.out.println(animal.name + ", возраст: " + animal.age);
        }

        Arrays.sort(animals);

        System.out.println("\nСортировка по возрасту:");
        for (Animal animal : animals) {
            System.out.println(animal.name + ", возраст: " + animal.age);
            animal.makeSound();
        }
    }
}


abstract class Animal implements Comparable<Animal> {
    String name;
    int age;

    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void makeSound();

    @Override
    public int compareTo(Animal other) {
        return Integer.compare(this.age, other.age);
    }
}

class Cat extends Animal {
    Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("кит ты маму мав?");
    }
}

class Dog extends Animal {
    Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Гав");
    }
}
