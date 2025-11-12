import java.util.Random;
import java.util.Scanner;

public class hangman {
	public static String[] word_list = { "sacripant", "flibustier", "cyrillique", "constitution", "virtuose" };
	public static Scanner scan = new Scanner(System.in);

	public static String select_word() {
		Random rng = new Random();
		return word_list[rng.nextInt(word_list.length)];
	}

	public static boolean check_user_input(String input) {
		if (input.length() == 1) {
			return true;
		} else {
			return false;
		}
	}

	public static String replace_in_hidden(String hidden_word, String word, String letter) {
		String[] word_by_letter = word.split("");
		String[] hidden_word_by_letter = hidden_word.split("");
		for (int i = 0; i < word_by_letter.length; i++) {
			if (word_by_letter[i].equals(letter)) {
				hidden_word_by_letter[i] = word_by_letter[i];
			}
		}
		hidden_word = "";
		for (int i = 0; i < hidden_word_by_letter.length; i++) {
			hidden_word = hidden_word + hidden_word_by_letter[i];
		}
		return hidden_word;
	}

	public static String ask_letter() {
		while (true) {
			System.out.println("input a letter");
			String user_input = scan.nextLine();
			if (check_user_input(user_input)) {
				return user_input;
			} else {
				System.out.println("your input must be only 1 letter");
			}
		}
	}

	public static boolean check_win(String word, String hidden_word) {
		if (word.equals(hidden_word)) {
			return false;
		}
		return true;
	}

	public static void main(String[] params) {
		String game_over_input = "";
		while (!game_over_input.equals("n")) {
			game_over_input = "";
			int chance_number = 7;
			String selected_word = select_word();
			String hidden_word = "";
			for (int i = 0; i < selected_word.length(); i++) {
				hidden_word = hidden_word + "_";
			}
			while (check_win(selected_word, hidden_word) && chance_number > 0) {
				System.out.println(hidden_word);
				System.out.println("you can do " + chance_number + " error(s)");
				String letter_input = ask_letter();
				if (selected_word.contains(letter_input) && !hidden_word.contains(letter_input)) {
					hidden_word = replace_in_hidden(hidden_word, selected_word, letter_input);
				} else {
					chance_number--;
				}
			}
			if (chance_number == 0) {
				System.out.println("you lost D:");
			} else {
				System.out.println("you won :D");
			}
			while (!(game_over_input.equals("y") || game_over_input.equals("n"))) {
				System.out.println("Wanna play again?(y/n)");
				game_over_input = scan.nextLine();
				game_over_input = game_over_input.toLowerCase();
			}
		}
	}
}
