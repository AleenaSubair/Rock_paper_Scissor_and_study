public class methods {


     //syntax for method
    // datatype name(){ 
    //  body of method }


    static int logic(int x, int y){
      int z;
      if(x>y){
        z=x+y;
      }
      else{
        z=x-y;
      }
      return z;
    }
  public static void main(String[] args) {
  int a=7;
  int b=8;

  int c=logic(a, b); // to do all the opertions in a and b which is described in logic method

  System.out.println(c);

   

  }
  
}
