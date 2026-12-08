package ru.mirea.task24;

import java.util.Objects;
interface Chair {}
final class VictorianChair implements Chair {
    private final int age;
    public VictorianChair(int age) { this.age = age; }
    public int getAge() { return age; }
}
final class MagicChair implements Chair {
    public void doMagic() { System.out.println("Магический стул"); }
}
final class FunctionalChair implements Chair {
    public int sum(int a, int b) { return Math.addExact(a, b); }
}
interface AbstractChairFactory {
    VictorianChair createVictorianChair();
    MagicChair createMagicanChair();
    FunctionalChair createFunctionalChair();
}
final class ChairFactory implements AbstractChairFactory {
    private final int victorianAge;
    ChairFactory(int victorianAge) { this.victorianAge = victorianAge; }
    public VictorianChair createVictorianChair() { return new VictorianChair(victorianAge); }
    public MagicChair createMagicanChair() { return new MagicChair(); }
    public FunctionalChair createFunctionalChair() { return new FunctionalChair(); }
}
final class Client {
    public Chair chair;
    public void setChair(Chair chair) { this.chair = Objects.requireNonNull(chair); }
    public void sit() {
        if (chair == null) throw new IllegalStateException("Стул не выбран");
        System.out.println("Клиент сел: " + chair.getClass().getSimpleName());
    }
    public void Sit(Chair chair) { setChair(chair); sit(); }
}
public class ChairDemo {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory(120);
        Client client = new Client();
        client.Sit(factory.createVictorianChair());
        client.Sit(factory.createMagicanChair());
        client.Sit(factory.createFunctionalChair());
    }
}
