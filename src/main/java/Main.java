/*

Zadanie3_6. Tekst – odwracanie i test palindromu

Wczytaj linię tekstu min. 10 znaków. Wypisz:

-tekst odwrócony,

-informację, czy (po znormalizowaniu) jest palindromem,

-liczbę znaków. 

*/

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    String text = "";

    Scanner scanner = new Scanner(System.in);
    System.out.print("Type a text: ");
    text = scanner.nextLine();
    if (text.length() >= 10) {
      for (int i = text.length() - 1; i >= 0; i--)
        System.out.print(text.charAt(i));

      System.out.println();
      List<String> list = new ArrayList<String>();
      for (int i = 0; i < text.length(); i++) {
        if (text.charAt(i) != ' ')
          list.add(text.charAt(i) + "");
      }
      Boolean flag = true;
      for (String s : list) {
        // System.out.print(s);
        for (int i = 0; i < list.size(); i++) {
          //System.out.print(list.get(i));
          //System.out.print(list.get(list.size() - 1 - i));
          //System.out.println();
          if (!list.get(i).equals(list.get(list.size() - 1 - i)))
            flag = false;
        }

      }
      if (flag)
        System.out.println("Palindrom");
      else
        System.out.println("Not palindrom");

      System.out.println("Number of characters: " + text.length());
    }

  }
}