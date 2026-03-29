import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.time.LocalDateTime;
import java.util.*;

public class CowsBulls {
    public static void main(String[] args) throws IOException {
        int[] guessNumber = genNumber();
        Scanner scanner = new Scanner(System.in);
        System.out.println(Arrays.toString(guessNumber));
        game(guessNumber, scanner);
    }

    public static int[] genNumber() {
        int[] result = new int[4];
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
        for (int i = 0; i < 4; i++) {
            Collections.shuffle(numbers);
            result[i] = numbers.getFirst();
            numbers.removeFirst();
        }
        return result;
    }

    public static int[] putNumber(Scanner scanner) {
        String text = scanner.nextLine();
        int[] result = new int[4];
        for (int i = 0; i < 4; i++) {
            if(i<text.length()) result[i] = text.charAt(i) - '0';
            else result[i] = 0;
        }
        return result;
    }

    public static int[] putNumber2() {
        Scanner scanner = new Scanner(System.in);
        String text = "";
        while (true) {
            text = scanner.nextLine();
            if (!(text.matches("[1-9]{4}")) || !(text.length() == 4 && text.chars().distinct().count() == 4)) {
                System.out.println("Invalid input, try again\n");
                continue;
            }
            break;
        }
        return text.chars().map(c -> c - '0').toArray();
    }

    public static int[] isCowBulls(int[] num1, int[] num2) {
        int cows = 0, bulls = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (num1[i] == num2[j]) {
                    if (i != j) cows++;
                    else bulls++;
                }
            }
        }
        return new int[]{cows, bulls};
    }

    public static void game(int[] guessedNumber, Scanner scanner) throws IOException {
        logGame("****************************************************************");
        logGame(Arrays.toString(guessedNumber));
        System.out.println("Game Started! I've guessed a four-digit number, try to guess?");
        System.out.println("Enter a four-digit number (without zero and non-repeating digits) ");
        logGame("Player number   COWS    BULLS");
        int moves = 0;
        while (true) {
            moves++;
            int[] playerNumber = putNumber(scanner);
            int[] cowsbulls = isCowBulls(playerNumber, guessedNumber);
            System.out.println("cows: " + cowsbulls[0] + ", bulls: " + cowsbulls[1]);
            logGame(printNumber(playerNumber)
                    + "             " + cowsbulls[0]
                    + "        " + cowsbulls[1]);
            if (cowsbulls[1] == 4) {
                System.out.println("You WIN!!!");
                logGame(LocalDateTime.now().toString());
                logGame("Moves made: " + moves);
                break;
            }
        }

    }

    public static String printNumber(int[] playerNumber) {
        String result = "";
        for (int num : playerNumber)
            result += num;
        return result;
    }

    public static void logGame(String message) {
        try (OutputStream out = new FileOutputStream("logs.txt", true)) {
            message += System.lineSeparator();
            out.write(message.getBytes());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
