public class RotationOfMatix {

  // rptation of the matrix by 90 degree clockwise
    public static void main(String[] args) {
      int[][] var1 = new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
      RotationMatixByNinetyDegree(var1);
    }

    public static void RotationMatixByNinetyDegree(int[][] arr){
      // first transpose of the matrix  
       for(int i =0; i <arr.length; i++){
        for(int j = 0; j<i ; j++){
          int temp = arr[i][j];
          arr[i][j] = arr[j][i];
          arr[j][i] = temp;
        }
       }

       for(int i=0 ; i< arr.length; i++){
        int a = 0;
        int b = arr[i].length-1;

        while (a<b){
         int temp = arr[i][a];
         arr[i][a]= arr[i][b];
         arr[i][b]= temp;

         a++;
         b--;
        }
       }


          //to print matrix 
       for (int i = 0; i < arr.length; i++) {
        for(int j = 0 ; j<arr[0].length; j++){
          System.out.print(arr[i][j] + " ");
        }
         System.out.println();
       }

      
    }
}