import java.util.Random;
import java.util.Scanner;

public class rockPaper {
  public static void main(String[] args) {
    Random r = new Random();


    System.out.println("choices: 1- Rock,2-Paper,3-scissor");


      System.out.println("enter your choice");
    Scanner sc = new Scanner(System.in);

    int user = sc.nextInt();
  

    int computer = r.nextInt(3);

    if(user == computer){
      System.out.println("Tie");
    }
    else if(user==1 && computer ==2){
      System.out.println("computer wins by choosing paper and user lose by choosing rock");
    }
     else if(user==1 && computer ==3){
      System.out.println("computer lose by choosing Scissor and user win by choosing rock");
  }
 else if(user==2 && computer ==1){
      System.out.println("user wins by choosing paper and computer lose by choosing rock");
}
 else if(user==3 && computer ==1){
      System.out.println("computer wins by choosing paper and user lose by choosing scissor");
  }
   else if(user==2 && computer ==3){
      System.out.println("user wins by choosing scissor and comput3er lose by choosing paper");
      
}
 else if(user==3 && computer ==2){
     System.out.println("computer wins by choosing scissor and user lose by choosing paper");  
}
  }
}
