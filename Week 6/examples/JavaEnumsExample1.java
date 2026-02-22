package week_6;

public class JavaEnumsExample1 {
    // Defining an enum
    enum DaysOfTheWeek {
        SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
    }

    public static void main(String[] args) {
        // Accessing the enum
        DaysOfTheWeek today = DaysOfTheWeek.FRIDAY;
        System.out.println(today);
    }
}