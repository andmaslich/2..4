class Animal {
    protected String name;
    private static int animalCount = 0;

    public Animal(String name) {
        this.name = name;
        animalCount++;
    }

    public void run(int distance) {
        if (distance <= maxRun()) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м.");
        }
    }

    public void swim(int distance) {
        if (maxSwim() < 0) {
            System.out.println(name + " не умеет плавать.");
        } else if (distance <= maxSwim()) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance + " м.");
        }
    }

    protected int maxRun() { return 0; }
    protected int maxSwim() { return 0; }

    public static int getAnimalCount() {
        return animalCount;
    }
}

class Dog extends Animal {
    private static int dogCount = 0;

    public Dog(String name) {
        super(name);
        dogCount++;
    }

    @Override
    protected int maxRun() { return 500; }

    @Override
    protected int maxSwim() { return 10; }

    public static int getDogCount() {
        return dogCount;
    }
}

class Cat extends Animal {
    private static int catCount = 0;
    private boolean satiety; // сытость

    public Cat(String name) {
        super(name);
        doglessCounterFix();
        satiety = false;
    }

    private void doglessCounterFix() {
        catCount++;
    }

    @Override
    protected int maxRun() { return 200; }

    @Override
    protected int maxSwim() { return -1; }

    public void eat(Bowl bowl, int amount) {
        if (bowl.tryEat(amount)) {
            satiety = true;
            System.out.println(name + " поел " + amount + " еды и сыт.");
        } else {
            System.out.println(name + " не хватило еды, остался голодным.");
        }
    }

    public boolean isSatiety() {
        return satiety;
    }

    public static int getCatCount() {
        return catCount;
    }
}

class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = Math.max(food, 0);
    }

    public boolean tryEat(int amount) {
        if (amount < 0 || amount > food) {
            return false;
        }
        food -= amount;
        return true;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
            System.out.println("В миску добавили " + amount + " еды. Теперь в миске: " + food);
        }
    }

    public int getFood() {
        return food;
    }
}

public class Main {
    public static void main(String[] args) {
        Dog bobik = new Dog("Бобик");
        Cat barsik = new Cat("Барсик");

        bobik.run(150);
        bobik.run(600);
        bobik.swim(8);
        bobik.swim(20);

        barsik.run(150);
        barsik.run(300);
        barsik.swim(5);

        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());

        System.out.println("----------------");

        Cat[] cats = {
                new Cat("Мурзик"),
                new Cat("Пушок"),
                new Cat("Мурка")
        };

        Bowl bowl = new Bowl(10);

        for (Cat cat : cats) {
            cat.eat(bowl, 5);
        }


        for (Cat cat : cats) {
            System.out.println(cat.name + " сыт: " + cat.isSatiety());
        }

        bowl.addFood(10);
        cats[0].eat(bowl, 20);
        cats[2].eat(bowl, 5);
        System.out.println("Еды в миске: " + bowl.getFood());
    }
}
