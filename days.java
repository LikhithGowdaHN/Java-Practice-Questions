enum Day{
    MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY
}

public class days {
    public static void main(String[] args) {
        System.out.println("days of the week");
        for ( Day day: Day.values()) {
            System.out.println(day);
        }

        String dayName="FRIDAY";
        Day selectedDay=Day.valueOf(dayName);
        System.out.println("\n Selected day: "+ selectedDay);

        System.out.println("\n ordinal values of each day:");
        for(Day day: Day.values()){
            System.out.println(day + "-->" + day.ordinal());
        }
    }
}
