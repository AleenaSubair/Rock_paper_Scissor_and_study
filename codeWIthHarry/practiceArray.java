public class practiceArray {
  public static void main(String[] args) {
    //problem 1 : sum 5 floats in an array
    //  float [] marks={45.7f, 67.8f, 63.4f, 99.2f, 100.0f};
    //  float sum=0;
    //  for(int i=0;i<marks.length;i++){
    //   sum=sum+ marks[i];
     
    //  }
    //   System.err.println(sum);
    



    // problem2:find the element is in the array or not


    //      float [] marks={45.7f, 67.8f, 63.4f, 99.2f, 100.0f};
    //  float num= 45.7f;
    //  int i = 0;
    //  if(marks[i]==num){
    //   System.err.println("integer is in the array");
    //  }




//problem 3: average of numbers in array
//  float [] marks={45.7f, 67.8f, 63.4f, 99.2f, 100.0f};
//      float sum=0;
//      for(int i=0;i<marks.length;i++){
//       sum=sum+ marks[i];
     
//      }
//      float avg = sum/5;
//       System.err.println(avg);
    




//problem 3:array of 2 * 3 matrics

// int [][] matrix;
// matrix=new int[2][3];

// matrix[0][0]=2;
// matrix[0][1]=3;
// matrix[0][2]=4;
// matrix[1][0]=5;
// matrix[1][1]=6;
// matrix[1][2]=7;

// for(int i=0;i<matrix.length;i++){
//   for(int j=0;j<matrix[i].length;j++){

//     System.out.print(matrix[i][j]);
//     System.out.print(" ");
//   }
//   System.out.println(" ");
// }





//sum of 2 matrix

int [][] mat1={{1, 2, 3},{4,5,6}};
int [][] mat2={{1, 2, 3},{4,5,6}};
int [][] ans={{0, 0, 0},{0,0,0}};

for(int i=0;i<mat1.length;i++){
  for(int j=0;j<mat1[i].length;j++){
   
    ans[i][j]=mat1[i][j]+mat2[i][j];
     System.out.print(ans[i][j]+ " ");
  }

  System.out.println(" ");
}

     }
     
  }

