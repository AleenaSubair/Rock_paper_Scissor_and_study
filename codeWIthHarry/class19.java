import java.util.Scanner;

public class class19 {

  public static void main(String[] args) {
    
    // int a = 10;
    // if(a==11){
    //   System.out.println("a is 11");
    
    // }
    // else{
    //   System.out.println("a is not 11");
    // }



//to find type of website

    Scanner sc = new Scanner(System.in);
    String site = sc.next();
    if(site.endsWith("com")){
      System.out.println("commercila");
    }
    else if(site.endsWith("in")){
      System.out.println("Indian");
    }
    else if(site.endsWith("org")){
      System.out.println("Organisation");
    }

  }
}