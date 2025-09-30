public class methodOverloading {

  
// method overloading: Same name different parameter


static void foo(){
  System.out.println("hey overloading");
}


static void foo(int a){
  System.out.println("hey overloading" + a );
}

static void foo(int b, int a){
  System.out.println("hey overloading" + a + b);
}


//use of void

  static void noreturn(){
    System.out.println("if there is no return type can use static void method name()");
  }



  // diffrence of array change ang integer change 


static void change(int a){
 a=87;
}


static void change2(int [] arrr){
  arrr[0] = 40;
}




  
  public static void main(String[] args) {
   
    foo();
    foo(0);
    foo(3, 0);
   
   
    noreturn();



    //CASE 2 : changing array
    int [] ar ={1,4,3,4,5};

    ar[0]=78;
    change2(ar);
    System.err.println(ar[0]);
// here the  out put will be the change given inthe above method which is 40 the ar which is name of array is has the address the name is reference of the array object so the changes in the method can change the main class 







    // CASE 1 :changing integer

    int x= 40;
    change(x);
    System.out.println(x);

    //out put will be 40 not 87

  }

  //static keyword used  to associate a method of a given class with the class rather than the object .Static method in a class is stored by all the object." used to Share a method by all object of a class"
  }
