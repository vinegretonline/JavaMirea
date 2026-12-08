package ru.mirea.task24;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
public class FactoryTest {
    static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    public static void main(String[] args) throws Exception {
        CompexAbstractFactory f = new ConcreteFactory();
        check(f.createComplex().toString().equals("0+0i"));
        check(f.CreateComplex(2, -5).add(f.CreateComplex(3, 1)).toString().equals("5-4i"));
        try { f.CreateComplex(Integer.MAX_VALUE, 0).add(f.CreateComplex(1, 0)); throw new AssertionError(); }
        catch (ArithmeticException expected) {}
        AbstractChairFactory chairs = new ChairFactory(12);
        check(chairs.createVictorianChair().getAge() == 12);
        check(chairs.createFunctionalChair().sum(2, 3) == 5);
        Client client = new Client(); client.Sit(chairs.createMagicanChair());
        Path tmp = Files.createTempFile("doc-test", ".txt");
        try {
            Files.writeString(tmp, "Проверка", StandardCharsets.UTF_8);
            ICreateDocument factory = new CreateTextDocument();
            IDocument doc = factory.CreateOpen(tmp);
            check(doc.path().equals(tmp)); doc.save(tmp);
            check(Files.readString(tmp).equals("Проверка"));
            check(factory.CreateNew().path() == null);
        } finally { Files.deleteIfExists(tmp); }
        System.out.println("FactoryTest: OK");
    }
}
