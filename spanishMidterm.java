import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;

public class spanishMidterm {
    static ArrayList<String> categories = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static HashMap<String, ArrayList<String>> questions = new HashMap<>();
    static HashMap<String, ArrayList<String>> answers = new HashMap<>();
    static int xp = 0;

    static boolean askQuestion(String category, int index) {
        System.out.println(questions.get(category).get(index));
        String response = input.nextLine();

        if (response.equalsIgnoreCase(answers.get(category).get(index))) {
            System.out.println("¡Correcto! +10 XP");
            xp += 10;
            System.out.println("XP = " + xp);
            return true;
        } else {
            System.out.println("Incorrecto. The answer was " + answers.get(category).get(index));
            System.out.println("XP = " + xp);
            return false;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        categories.add("Present");
        categories.add("OD/OI");
        categories.add("Gustar");
        categories.add("Pretérito");
        categories.add("Imperfecto");
        categories.add("Accents");
        categories.add("SE");
        categories.add("Adverbs");
        categories.add("Por vs. Para");

        for (int i = 0; i < categories.size(); i++) {
            questions.put(categories.get(i), new ArrayList<>());
            answers.put(categories.get(i), new ArrayList<>());
        }

        File file = new File("questions.txt");
        Scanner fileInput = new Scanner(file);

        while (fileInput.hasNextLine()) {
            String line = fileInput.nextLine();
            String[] parts = line.split("\\|");

            questions.get(parts[0]).add(parts[1]);
            answers.get(parts[0]).add(parts[2]);
        }

        fileInput.close();

        String selectedCategory = "";

        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }

        while (true) {
            int choice = input.nextInt();
            input.nextLine();

            if (choice >= 1 && choice <= categories.size()) {
                selectedCategory = categories.get(choice - 1);
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        for (int i = 0; i < questions.get(selectedCategory).size(); i++) {
            askQuestion(selectedCategory, i);
        }

        System.out.println("Final XP: " + xp);
    }
}