package U2T5;

public class StringLoops {
  // default constructor; no instance variables
  public StringLoops() { }


public int countCharacters(String character, String searchString) {
    String lowerCharacter = character.toLowerCase();
    String lowerSearchString = searchString.toLowerCase();
    int count = 0;

    for (int i = 0; i < lowerSearchString.length(); i++) {
      String currentChar = lowerSearchString.substring(i, i + 1);

      if (currentChar.equals(lowerCharacter)) {
        count++;
      }
    }
    return count;
  }

  public String reverseString(String origString) {
    String reversed="";
    for(int i=origString.length()-1; i >= 0;i--){
        reversed += origString.substring(i, i + 1);
    }
    return reversed;
    }
}