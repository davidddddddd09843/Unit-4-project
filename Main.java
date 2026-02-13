import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String fileData = "";
        try {
            File f = new File("src/data");
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();
                fileData += line + "\n";
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        String[] lines = fileData.split("\n");
        int fiveKindCount = 0;
        int fourKindCount = 0;
        int fullHouseCount = 0;
        int threeKindCount = 0;
        int twoPairCount = 0;
        int onePairCount = 0;
        int highCardCount = 0;

        for (String line : lines) {
            String[] numbers = line.split(",");
            String[] bid = numbers[4].split("\\|");
            numbers[4] = bid[0];
            PlainPoker hand = new PlainPoker();
            int handType = hand.handDetector(numbers);
            if (handType == 1) {
                highCardCount++;
            }
            else if (handType == 2) {
                onePairCount++;
            }
            else if (handType == 3) {
                twoPairCount++;
            }
            else if (handType == 4) {
                threeKindCount++;
            }
            else if (handType == 5) {
                fullHouseCount++;
            }
            else if (handType == 6) {
                fourKindCount++;
            }
            else if (handType == 7) {
                fiveKindCount++;
            }
        }
        String[] score1 = new String[highCardCount];
        String[] score2 = new String[onePairCount];
        String[] score3 = new String[twoPairCount];
        String[] score4 = new String[threeKindCount];
        String[] score5 = new String[fullHouseCount];
        String[] score6 = new String[fourKindCount];
        String[] score7 = new String[fiveKindCount];
        int highCardCountCurrent = 0;
        for (int i = 0; i < lines.length; i++) {
            String[] numbers2 = lines[i].split(",");
            PlainPoker hand = new PlainPoker();
            int handNumber = hand.handDetector(lines);
            if (handNumber == 1) {
                score1[highCardCount - highCardCountCurrent] = lines[i];
                highCardCountCurrent++;
            }
        }
        System.out.println(Arrays.toString(score1));
        System.out.println("Number of five of a kind hands: " + fiveKindCount);
        System.out.println("Number of full house hands: " + fullHouseCount);
        System.out.println("Number of four of a kind hands: " + fourKindCount);
        System.out.println("Number of three of a kind hands: " + threeKindCount);
        System.out.println("Number of two pair hands: " + twoPairCount);
        System.out.println("Number of one pair hands: " + onePairCount);
        System.out.println("Number of high card hands: " + highCardCount);
    }

}