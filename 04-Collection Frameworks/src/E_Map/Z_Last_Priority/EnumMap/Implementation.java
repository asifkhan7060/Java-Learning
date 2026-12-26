package E_Map.Z_Last_Priority.EnumMap;

import java.util.*;

public class Implementation {

    enum Day { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY }

    public static void main(String[] args) {
        constructors();
        orderAndNulls();
        shallowCopy();
        updateMethods();
    }

    // ==========================================================
    // 1. EnumMap(Class), EnumMap(EnumMap) and EnumMap(Map)
    // ==========================================================

    private static void constructors() {
        EnumMap<Day, String> empty = new EnumMap<>(Day.class);
        EnumMap<Day, String> copyOfEmpty = new EnumMap<>(empty);
        copyOfEmpty.put(Day.MONDAY, "Java");
        System.out.println("Copied empty EnumMap: " + copyOfEmpty);

        Map<Day, String> ordinary = new HashMap<>();
        try {
            new EnumMap<>(ordinary);
        } catch (IllegalArgumentException expected) {
            System.out.println("An empty ordinary map cannot supply the enum type.");
        }
        ordinary.put(Day.THURSDAY, "Docker");
        ordinary.put(Day.FRIDAY, "AWS");
        EnumMap<Day, String> fromMap = new EnumMap<>(ordinary);
        System.out.println("Copied HashMap: " + fromMap);
    }

    // ==========================================================
    // 2. Declaration order, key type, duplicates and traversal
    // ==========================================================

    private static void orderAndNulls() {
        EnumMap<Day, String> schedule = new EnumMap<>(Day.class);
        schedule.put(Day.WEDNESDAY, "Spring");
        schedule.put(Day.MONDAY, "Java");
        System.out.println("\nSchedule: " + schedule); // Monday, then Wednesday
        System.out.println("Possible keys: " + Day.values().length); // 7
        System.out.println("Stored entries: " + schedule.size());     // 2
        for (Day day : Day.values()) {
            System.out.println(day + " has ordinal " + day.ordinal());
        }
        System.out.println("Old Monday: " + schedule.put(Day.MONDAY, "Revision"));
        schedule.put(Day.TUESDAY, null);
        System.out.println("Has Tuesday: " + schedule.containsKey(Day.TUESDAY)); // true
        try {
            schedule.put(null, "Rest");
        } catch (NullPointerException expected) {
            System.out.println("EnumMap rejects a null key.");
        }

        // schedule.put("FRIDAY", "Java"); // Compile-time error, the key type is Day.
        Map<Day, String> view = schedule;
        for (Map.Entry<Day, String> entry : view.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        Iterator<Day> days = view.keySet().iterator();
        while (days.hasNext()) System.out.println("Scheduled: " + days.next());
    }

    // ==========================================================
    // 3. clone() copies the map but shares the mutable employees
    // ==========================================================

    private static final class Employee {
        String name;
        Employee(String name) { this.name = name; }
    }

    private static void shallowCopy() {
        EnumMap<Day, Employee> original = new EnumMap<>(Day.class);
        original.put(Day.MONDAY, new Employee("Rudra"));
        original.put(Day.TUESDAY, new Employee("Haya"));
        EnumMap<Day, Employee> copy = original.clone();
        copy.remove(Day.TUESDAY);
        copy.get(Day.MONDAY).name = "Virat";
        System.out.println("\nOriginal size: " + original.size()); // 2
        System.out.println("Original Monday: " + original.get(Day.MONDAY).name); // Virat
    }

    // 4. Common Map operations still work with enum keys.
    private static void updateMethods() {
        EnumMap<Day, Integer> attendance = new EnumMap<>(Day.class);
        attendance.put(Day.MONDAY, 10);
        attendance.compute(Day.MONDAY, (day, n) -> n + 1);
        attendance.computeIfAbsent(Day.TUESDAY, day -> 20);
        attendance.computeIfPresent(Day.TUESDAY, (day, n) -> n + 2);
        attendance.merge(Day.MONDAY, 5, Integer::sum);
        attendance.replaceAll((day, n) -> n * 2);
        attendance.forEach((day, n) -> System.out.println(day + " -> " + n));
        // MONDAY -> 32, TUESDAY -> 44
    }
}
