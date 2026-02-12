import java.util.Arrays;

public class PlainPoker {

    public int handDetector(String[] hand){
        int handCountFinal = 0;
        int fiveKindCount = 0;
        int fourKindCount = 0;
        int fullHouseCount = 0;
        int threeKindCount = 0;
        int twoPairCount = -1;
        int onePairCount = 0;
        int highCardCount = 0;
        boolean aboveOne = false;
        int count = 0;
        boolean threeKind = false;
        boolean isTwo = false;
        int[] cardFrequency = {0,0,0,0,0,0,0,0,0,0,0,0,0};
        for (String s : hand) {
            switch (s) {
                case "Ace" -> cardFrequency[0]++;
                case "2" -> cardFrequency[1]++;
                case "3" -> cardFrequency[2]++;
                case "4" -> cardFrequency[3]++;
                case "5" -> cardFrequency[4]++;
                case "6" -> cardFrequency[5]++;
                case "7" -> cardFrequency[6]++;
                case "8" -> cardFrequency[7]++;
                case "9" -> cardFrequency[8]++;
                case "10" -> cardFrequency[9]++;
                case "Jack" -> cardFrequency[10]++;
                case "Queen" -> cardFrequency[11]++;
                case "King" -> cardFrequency[12]++;
            }
        }
        for (int i : cardFrequency) {
            if (i == 2) {
                isTwo = true;
            }
            if (i == 5) {
                fiveKindCount++;
                twoPairCount = 0;
            }
            else if (i == 4) {
                fourKindCount++;
                twoPairCount = 0;
            }
            else if (i == 3) {
                threeKindCount++;
                threeKind = true;
            }
            if (i == 2) {
                for (int a : cardFrequency){
                    if (a == 2){
                        count++;
                    }
                }
                if (count == 2){
                    twoPairCount++;
                }
                else {
                    onePairCount++;
                    twoPairCount = 0;
                }
            }
            count = 0;
            if (i > 1){
                aboveOne = true;
            }
        }
        if (threeKind) {
            onePairCount = 0;
            twoPairCount = 0;
            if (isTwo) {
                fullHouseCount++;
                threeKindCount = 0;
            }
        }
        if (!aboveOne){
            highCardCount++;
            twoPairCount = 0;
        }
        if (highCardCount == 1){
            handCountFinal++;
        }
        else if (onePairCount == 1){
            handCountFinal += 2;
        }
        else if (twoPairCount == 1){
            handCountFinal += 3;
        }
        else if (threeKindCount == 1){
            handCountFinal += 4;
        }
        else if (fullHouseCount == 1){
            handCountFinal += 5;
        }
        else if (fourKindCount == 1){
            handCountFinal += 6;
        }
        else if (fiveKindCount == 1){
            handCountFinal += 7;
        }
        return handCountFinal;
    }

}
