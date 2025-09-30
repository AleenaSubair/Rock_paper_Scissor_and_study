public class variableArguments {


  static int sum(int ...arr){
    // available as int[] arr
    int result=0;

    for(int a:arr){
      result+=a;
    }
    return result;
  }
  public static void main(String[] args) {
    System.out.println("sum of 2,7,8,8 is " + sum(2,7,8,8));

    System.out.println("sum of 5,2,345,67 is  : " + sum(5,2,345,67));

    //System.out.println("if no argument"+sum(null));  : show  exception in intellij gives 0


    // if need to code like one argument is necessary 
    //  static int sum(int x,int ... arr) :  give like this


  }
}



//SYntax : public static void foo(int...arr)
//{
      // arr is available as int[]arr
//}    :instead of creating more and more methods to print the some of 2 numbers,3 numbers and 4 numbers  can use this varargs method which is an array it uses triple dot ethra argument venelm method sveekarikkm if we use this