package ru.mirea.task2.opt1;

public class TestAuthor {

    public static void main(String[] args) {
        Author a1 = new Author("Автор А", "author-a@example.com", 'm');
        Author a2 = new Author("Автор Б", "author-b@example.com", 'f');

        System.out.println(a1);
        System.out.println(a2);

        System.out.println("Имя: " + a1.getName());
        System.out.println("Почта: " + a1.getEmail());
        System.out.println("Пол: " + a1.getGender());

        a1.setEmail("author-updated@example.com");
        System.out.println("После смены почты: " + a1);
    }
}
