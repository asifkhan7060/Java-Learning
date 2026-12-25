import java.util.EnumSet;
import java.util.Arrays;
import java.util.List;

/**
 * 📌 EnumSet Implementation
 *
 * Demonstrates EnumSet factory methods, basic operations,
 * and working with enum constants.
 */
public class Implementation {

    /**
     * 🎨 Enum representing days of the week.
     */
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY,
        THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    public static void main(String[] args) {

        // 1️⃣ noneOf() - Creates an empty EnumSet
        EnumSet<Day> emptyDays = EnumSet.noneOf(Day.class);
        System.out.println("Empty Set: " + emptyDays);


        // 2️⃣ allOf() - Adds all enum constants
        EnumSet<Day> allDays = EnumSet.allOf(Day.class);
        System.out.println("All Days: " + allDays);


        // 3️⃣ of() - Creates a Set with specific elements
        EnumSet<Day> singleDay = EnumSet.of(Day.MONDAY);

        EnumSet<Day> weekend = EnumSet.of(
                Day.SATURDAY,
                Day.SUNDAY
        );

        System.out.println("Single Day: " + singleDay);
        System.out.println("Weekend: " + weekend);


        // 4️⃣ range() - Creates a Set within a given range
        EnumSet<Day> weekdays = EnumSet.range(
                Day.MONDAY,
                Day.FRIDAY
        );

        System.out.println("Weekdays: " + weekdays);


        // 5️⃣ complementOf() - Returns missing enum constants
        EnumSet<Day> nonWeekend = EnumSet.complementOf(weekend);

        System.out.println("Non-Weekend: " + nonWeekend);


        // 6️⃣ copyOf() - Copies an existing EnumSet
        EnumSet<Day> weekendCopy = EnumSet.copyOf(weekend);

        System.out.println("Weekend Copy: " + weekendCopy);


        // 7️⃣ copyOf(Collection) - Creates EnumSet from a Collection
        List<Day> selectedDays = Arrays.asList(
                Day.MONDAY,
                Day.WEDNESDAY,
                Day.FRIDAY
        );

        EnumSet<Day> selectedCopy = EnumSet.copyOf(selectedDays);

        System.out.println("Collection Copy: " + selectedCopy);


        // 8️⃣ Basic Set Operations
        EnumSet<Day> workingDays = EnumSet.noneOf(Day.class);

        workingDays.add(Day.MONDAY);
        workingDays.add(Day.TUESDAY);
        workingDays.add(Day.WEDNESDAY);

        System.out.println("\nWorking Days: " + workingDays);

        // 🔍 Check whether an element exists
        System.out.println("Contains MONDAY: "
                + workingDays.contains(Day.MONDAY));

        // ❌ Remove an element
        workingDays.remove(Day.TUESDAY);
        System.out.println("After Removal: " + workingDays);

        // 📊 Get number of elements
        System.out.println("Size: " + workingDays.size());

        // 🧹 Remove all elements
        workingDays.clear();
        System.out.println("After Clear: " + workingDays);
    }
}