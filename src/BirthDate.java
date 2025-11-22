import java.util.Scanner;

public class BirthDate {

    public static String getBirthDate(Scanner pipe, String prompt, String regEx) {
        String dateStr;
        int month, day, year;
        boolean validDate = false;

        do {
            // Step 1: Get user input that matches regex
            dateStr = SafeInput.getRegExString(pipe,
                    "Enter date (MM/DD/YYYY)", regEx);

            // Step 2: Split the input
            String[] sepDate = dateStr.split("/");

            // Step 3: Parse integers
            month = Integer.parseInt(sepDate[0]);
            day = Integer.parseInt(sepDate[1]);
            year = Integer.parseInt(sepDate[2]);

            // Step 4: Validate day for the month
            switch (month) {
                case 2 -> { // Feb
                    if (day <= 29) validDate = true;
                    else System.out.println("Invalid day for February!");
                }
                case 4, 6, 9, 11 -> { // 30-day months
                    if (day <= 30) validDate = true;
                    else System.out.println("Invalid day for month " + month);
                }
                default -> { // 31-day months
                    if (day <= 31) validDate = true;
                    else System.out.println("Invalid day for month " + month);
                }
            }

        } while (!validDate);

        return String.format("%02d/%02d/%04d", month, day, year);
    }
}
