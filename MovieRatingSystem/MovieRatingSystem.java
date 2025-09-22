import java.util.Scanner;

public class MovieRatingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Ask for user's name
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Step 2: Ask for 5 movies and ratings
        String[] movies = new String[5];
        int[] ratings = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter the name of movie " + (i + 1) + ": ");
            movies[i] = sc.nextLine();

            int rate;
            do {
                System.out.print("Rate " + movies[i] + " (1-10): ");
                while (!sc.hasNextInt()) { // ensure user enters a number
                    System.out.println("Please enter a number between 1 and 10.");
                    sc.next(); // discard invalid input
                }
                rate = sc.nextInt();
                sc.nextLine(); // consume leftover newline
                if (rate < 1 || rate > 10) {
                    System.out.println("Please enter a valid rating between 1 and 10.");
                }
            } while (rate < 1 || rate > 10);
            ratings[i] = rate;
        }

        // Step 3: Calculate average rating
        int sum = 0;
        for (int r : ratings) {
            sum += r;
        }
        double average = sum / 5.0;
        System.out.println("Your average rating is: " + average);

        // Step 4: Classification based on average
        if (average >= 9) {
            System.out.println("You are a cinephile!");
        } else if (average >= 7) {
            System.out.println("You enjoy movies quite a bit.");
        } else if (average >= 5) {
            System.out.println("You have mixed feelings about movies.");
        } else {
            System.out.println("You are a tough critic!");
        }

        // Step 5: Nested if for favorite and low-rated movies
        boolean foundPerfect = false;
        boolean foundLow = false;
        for (int r : ratings) {
            if (r == 10) foundPerfect = true;
            if (r < 4) foundLow = true;
        }

        if (foundPerfect) {
            System.out.println("Wow! You found a masterpiece.");
        }
        if (foundLow) {
            System.out.println("That movie didn’t impress you much.");
        }

        // Step 6: Logical operators for consistent ratings
        boolean allHigh = true;
        boolean anyVeryLow = false;
        for (int r : ratings) {
            if (r < 7) allHigh = false;
            if (r < 3) anyVeryLow = true;
        }

        if (allHigh) {
            System.out.println("You seem to enjoy most movies.");
        } else if (anyVeryLow) {
            System.out.println("You have strong opinions on movies!");
        }

        // Step 7: Switch statement for favorite genre
        System.out.print("Enter your favorite genre (Action, Comedy, Horror, Drama, Sci-Fi): ");
        String genre = sc.nextLine().trim();
        genre = genre.substring(0,1).toUpperCase() + genre.substring(1).toLowerCase();

        switch (genre) {
            case "Action":
                System.out.println("You love excitement and thrills!");
                break;
            case "Comedy":
                System.out.println("You enjoy a good laugh.");
                break;
            case "Horror":
                System.out.println("You have a taste for fear!");
                break;
            case "Drama":
                System.out.println("You appreciate deep storytelling.");
                break;
            case "Sci-fi":
                System.out.println("You love futuristic and imaginative worlds!");
                break;
            default:
                System.out.println("Interesting choice!");
        }

        // Step 8: Conditional operator for recommendation
        String recommendation = (genre.equals("Sci-fi")) ? "Interstellar" : "The Dark Knight";
        System.out.println("We recommend you watch: " + recommendation);

        sc.close();
    }
}


