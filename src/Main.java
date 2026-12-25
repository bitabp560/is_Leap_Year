public class Main {
    public static void main(String[] args) {
        System.out.println(isLeapYear(2400));
        //1600, 2000, 2400 =>true value
        //1700, 1800, 1900, 2100, 2200, 2300, 2500, 2600 => false value
    }

    public static boolean isLeapYear(int year) {
        if ((year >= 1) && (year <= 9999)) {
            return (year % 4 == 0) && (year % 100 == 0) && (year % 400 == 0);
        }
        return false;
    }
}
