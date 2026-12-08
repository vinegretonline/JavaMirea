package ru.mirea.task3;

import java.util.Map;
import java.lang.reflect.Modifier;

public final class WrapperTable {
    private record Row(String label, String method, boolean primitive, boolean radix, boolean isStatic) {}

    private static final Map<Class<?>, Class<?>> TYPES = Map.of(
            Boolean.class, boolean.class, Byte.class, byte.class, Character.class, char.class,
            Double.class, double.class, Float.class, float.class, Integer.class, int.class,
            Long.class, long.class, Short.class, short.class);

    private static boolean hasMethod(Class<?> wrapper, Row row) {
        Class<?> primitive = TYPES.get(wrapper);
        Class<?>[] parameters = row.primitive()
                ? row.radix() ? new Class<?>[]{primitive, int.class} : new Class<?>[]{primitive}
                : row.radix() ? new Class<?>[]{String.class, int.class}
                : row.method().startsWith("parse") ? new Class<?>[]{String.class} : new Class<?>[0];
        String name = row.method().equals("parseXxx") ? "parse" + (wrapper == Integer.class ? "Int" : wrapper.getSimpleName()) : row.method();
        try {
            return Modifier.isStatic(wrapper.getMethod(name, parameters).getModifiers()) == row.isStatic();
        } catch (NoSuchMethodException absent) {
            return false;
        }
    }

    public static void main(String[] args) {
        Class<?>[] wrappers = {Boolean.class, Byte.class, Character.class, Double.class,
                Float.class, Integer.class, Long.class, Short.class};
        Row[] rows = {
                new Row("byteValue", "byteValue", false, false, false),
                new Row("doubleValue", "doubleValue", false, false, false),
                new Row("floatValue", "floatValue", false, false, false),
                new Row("intValue", "intValue", false, false, false),
                new Row("longValue", "longValue", false, false, false),
                new Row("shortValue", "shortValue", false, false, false),
                new Row("parseXxx", "parseXxx", false, false, true),
                new Row("parseXxx with radix", "parseXxx", false, true, true),
                new Row("valueOf with radix", "valueOf", false, true, true),
                new Row("toString()", "toString", false, false, false),
                new Row("toString(primitive)", "toString", true, false, true),
                new Row("toString(primitive,radix)", "toString", true, true, true)
        };
        System.out.printf("%-27s", "Method");
        for (Class<?> wrapper : wrappers) {
            System.out.printf("%10s", wrapper.getSimpleName());
        }
        System.out.println("  isStatic");
        for (Row row : rows) {
            System.out.printf("%-27s", row.label());
            for (Class<?> wrapper : wrappers) {
                System.out.printf("%10s", hasMethod(wrapper, row) ? "x" : "");
            }
            System.out.println("  " + row.isStatic());
        }
    }
}
