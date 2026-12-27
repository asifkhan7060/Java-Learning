package E_Map.Z_Last_Priority.EnumMap;

import java.util.*;

public class Implementation {

    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    public static void main(String[] args) {

        /*
         * ==========================================================
         *                 Methods Inherited from Map
         * ==========================================================
         */

        // Already implemented in E_Map/Implementation.java (PGUR5C).
        //
        // Put     -> put(), putAll(), putIfAbsent()
        // Get     -> get(), getOrDefault()
        // Update  -> replace(), replaceAll(), compute(), computeIfAbsent(),
        //            computeIfPresent(), merge()
        // Remove  -> remove(key), remove(key, value)
        // Check   -> containsKey(), containsValue()
        // Count   -> size(), isEmpty()
        // Clear   -> clear()
        // Convert -> keySet(), values(), entrySet() return views
        // Compare -> equals(), hashCode()
        //
        // Traversal -> forEach()


        /*
         * ==========================================================
         *                Basic EnumMap Implementation
         * ==========================================================
         */

        // In EnumSet we stored days. In EnumMap each day has a value.
        // Key -> one Day constant. Value -> subject to study.

        EnumMap<Day, String> schedule = new EnumMap<>(Day.class);

        schedule.put(Day.WEDNESDAY, "Spring");
        schedule.put(Day.MONDAY, "Java");

        System.out.println("Timetable     : " + schedule); // {MONDAY=Java, WEDNESDAY=Spring}
        System.out.println("Possible Days : " + Day.values().length); // 7
        System.out.println("Stored Pairs  : " + schedule.size());     // 2

        // Why is Monday first? EnumMap follows the order declared in Day.
        // Tuesday has no mapping yet, so we skipped it.

        schedule.put(Day.MONDAY, "SQL");  // Same key, new subject.
        schedule.put(Day.FRIDAY, "SQL");  // Duplicate value allowed.
        schedule.put(Day.TUESDAY, null);  // No subject decided yet.

        // schedule.put("FRIDAY", "Java"); // Compile-time error. "FRIDAY" is a String.
        // schedule.put(null, "Java");     // NullPointerException. The key must be a Day.

        System.out.println("\nUpdated Timetable : " + schedule);
        System.out.println("Has Tuesday? " + schedule.containsKey(Day.TUESDAY)); // true
        System.out.println("Has Sunday?  " + schedule.containsKey(Day.SUNDAY));  // false


        // ---------------------------------------------------------
        // Day.values() vs schedule.values()
        // ---------------------------------------------------------

        // Day.values() lists every constant in the enum.
        // schedule.values() lists the subjects actually stored in the map.

        System.out.println("\nDays     : " + Arrays.toString(Day.values()));
        System.out.println("Subjects : " + schedule.values()); // [SQL, null, Spring, SQL]

        Day day = Day.valueOf("WEDNESDAY");

        System.out.println("Name     : " + day.name());     // WEDNESDAY
        System.out.println("Position : " + day.ordinal());  // 2, counting starts at 0.
        System.out.println("Subject  : " + schedule.get(day)); // Spring

        // EnumMap uses an array indexed by the enum's declaration position.
        // Day.valueOf("Wednesday"); // IllegalArgumentException. Match the exact name.


        // ---------------------------------------------------------
        // Using For Each
        // ---------------------------------------------------------

        System.out.println("\nScheduled Days");

        for (Map.Entry<Day, String> entry : schedule.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // ---------------------------------------------------------
        // Using Iterator
        // ---------------------------------------------------------

        Iterator<Day> days = schedule.keySet().iterator();

        System.out.println("\nUsing Iterator");

        while (days.hasNext()) {
            System.out.println(days.next());
        }

        // The iterator may see later changes. EnumMap still needs coordination
        // when multiple threads share the map and a thread writes to it.


        /*
         * ==========================================================
         *                      Constructors (3)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // EnumMap(Class)
        // ---------------------------------------------------------

        EnumMap<Day, String> map1 = new EnumMap<>(Day.class);

        System.out.println("\nEnumMap(Day.class)");
        System.out.println("Empty Map : " + map1); // {}

        // Day.class supplies the key type even when the map is empty.


        // ---------------------------------------------------------
        // EnumMap(EnumMap)
        // ---------------------------------------------------------

        EnumMap<Day, String> map2 = new EnumMap<>(map1);

        map2.put(Day.MONDAY, "Java");

        System.out.println("\nEnumMap(EnumMap)");
        System.out.println("Original : " + map1); // {}
        System.out.println("Copy     : " + map2); // {MONDAY=Java}


        // ---------------------------------------------------------
        // EnumMap(Map)
        // ---------------------------------------------------------

        Map<Day, String> subjects = new HashMap<>();

        // new EnumMap<>(subjects); // IllegalArgumentException while this HashMap is empty.
        // Java needs a key to discover the enum type in an ordinary map.

        subjects.put(Day.FRIDAY, "SQL");
        subjects.put(Day.MONDAY, "Java");

        EnumMap<Day, String> map3 = new EnumMap<>(subjects);

        System.out.println("\nEnumMap(Map)");
        System.out.println(map3); // {MONDAY=Java, FRIDAY=SQL}


        /*
         * ==========================================================
         *             EnumMap Specific Method - clone()
         * ==========================================================
         */

        // Suppose we study more than one subject in a day.
        // Each value is now an ArrayList.

        EnumMap<Day, List<String>> original = new EnumMap<>(Day.class);

        original.put(Day.MONDAY, new ArrayList<>());
        original.get(Day.MONDAY).add("Java");
        original.put(Day.TUESDAY, new ArrayList<>());

        EnumMap<Day, List<String>> copy = original.clone(); // No cast needed.

        System.out.println("\nBefore Modifying the Clone");
        System.out.println("Original : " + original);
        System.out.println("Clone    : " + copy);

        copy.remove(Day.TUESDAY);        // Only the clone loses Tuesday.
        copy.get(Day.MONDAY).add("SQL"); // Both maps share Monday's list.

        System.out.println("\nAfter Modifying the Clone");
        System.out.println("Original : " + original); // {MONDAY=[Java, SQL], TUESDAY=[]}
        System.out.println("Clone    : " + copy);     // {MONDAY=[Java, SQL]}


        /*
         * ==========================================================
         *               Practice - Updating Attendance
         * ==========================================================
         */

        EnumMap<Day, Integer> attendance = new EnumMap<>(Day.class);

        attendance.put(Day.MONDAY, 10);

        System.out.println("\nBefore Updates : " + attendance);

        attendance.compute(Day.MONDAY, (key, count) -> count + 1);           // 10 -> 11
        attendance.computeIfAbsent(Day.TUESDAY, key -> 20);                  // Add Tuesday.
        attendance.computeIfPresent(Day.TUESDAY, (key, count) -> count + 2); // 20 -> 22
        attendance.merge(Day.MONDAY, 5, Integer::sum);                       // 11 -> 16

        System.out.println("After Updates  : " + attendance); // {MONDAY=16, TUESDAY=22}

        System.out.println("\nEnumMap Implementation Completed.");

    }
}
