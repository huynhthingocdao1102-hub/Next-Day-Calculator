public class NextDayCalculator {

    public static int[] nextDay(int day, int month, int year) {
        int[] daysInMonth = {31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31};
        day++;

        if (day > daysInMonth[month - 1]) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        return new int[]{day, month, year};
    }
}