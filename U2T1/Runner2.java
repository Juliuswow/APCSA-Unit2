public class Runner2{
    public static void main(String[] args) {
            int score = 85;
            String grade="";
    if (score < 60) {
      grade = "F";
    }
    if (score >= 60) {
      grade = "D";
    }
    if (score >= 70) {
      grade = "C";
    }
    if (score >= 80) {
      grade = "B";
    }
    if (score >= 90) {
      grade = "A";
    }
    System.out.println(grade);


    }



}