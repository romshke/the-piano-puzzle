import java.io.File;
import java.util.*;

public class Main {

    static String shortestSequence(String notes) {
        char[] noteArray = notes.toCharArray();
        String result = "";

        for (int i = 0; i < notes.length(); i++) {
            StringBuilder stringBuilder = new StringBuilder();
            Set<Character> uniqueNotes = new HashSet<>();

            for (int j = i;  j < noteArray.length; j++) {
                if (uniqueNotes.size() == 7) {
                    break;
                }
                uniqueNotes.add(noteArray[j]);
                stringBuilder.append(noteArray[j]);
            }

            if (result.isEmpty())  {
                result = stringBuilder.toString();
            } else if (uniqueNotes.size() == 7) {
                result = result.length() <= stringBuilder.length() ?
                        result : stringBuilder.toString();
            }
        }

        return result;
    }

    public static void main(String[] args) {
        File file = new File("src/main/resources/hyperskill-dataset-117376652.txt");

        try (Scanner scanner = new Scanner(file)) {
            String notes =  scanner.nextLine();
            System.out.println(shortestSequence(notes));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
