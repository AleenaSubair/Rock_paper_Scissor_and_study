public class Recursion {


  static void fibonacci(int x){
    
    int first=0,second=1;

    for(int i =0;i<=x;i++){
      System.out.println(first + " ");

      int next = first+second;
      first=second;
      second=next;
      
    }
    System.out.println();
   
  }





  static int factorialIterative(int n){
    if(n==0||n==1){
      return 1;
    }
    else{
      int product =1;
      for(int i=1;i<=n;i++){
        product *= i;
        
      }
      return product;
    }
  }



  
  static int  factorial(int a){

    if(a==0 || a==1){
      return 1;
    }else{
      return a *factorial(a-1);
    }
  }
  public static void main(String[]args){

    
    System.out.println("factorial of 8 = "+ factorial(8));
    System.out.println(factorialIterative(9));
    fibonacci(10);

  }
  
}


// recursion is a function which can call itself