
import java.util.Scanner;

public class GradeCalculator {



  public   static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      int total_Marks = 0;

      System.out.print("Enter the Total Marks:");
      int total_Number = input.nextInt();
      System.out.print("Enter the total Subject to add Numbers:");
      int total_subject = input.nextInt();
      int[] Marks = new int[total_subject];
      for (int i = 0; i < Marks.length; i++) {
          System.out.print("Enter the Subjects MArks: ");
          int Number = input.nextInt();
          Marks[i] = Number;
          total_Marks += Marks[i];
      }

      System.out.println("Total marks is :" + total_Marks);

      int Choice;
      do {
          System.out.println("1: Grade Calculate ");
          System.out.println("2: Exits");
          System.out.println("Enter 1 to Calculate Grade ");
          Choice = input.nextInt();
          double result;
          switch (Choice) {

              case 1:

                  System.out.println("Your Grade is :");
                      result =(double) total_Marks / total_Number * 100;
                      System.out.print("Your percentage is :"+ result);
                      if (result >= 90) {
                          System.out.println("Grade:`A`");
                      } else if (result >=80) {
                          System.out.println("Grade:B");
                      } else if (result >= 70) {
                          System.out.println("Grade:C");

                      } else if (result >= 60) {
                          System.out.println("Grade:D");
                      } else {
                          System.out.println("Students is fail;");
                      }

                  break;
          }
      } while (Choice != 2);
      input.close();
  }
}
