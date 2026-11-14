public class Patterns {
   public static void pattern1(int var0) {
      for(int var1 = 0; var1 < var0; ++var1) {
         for(int var2 = 0; var2 < var0; ++var2) {
            System.out.print(" * ");
         }

         System.out.println();
      }

   }
   public static void pattern2(int n){
      for(int i = 0; i < n; i++){
         for(int j = 0; j < i+1; j++){
            System.out.print("*");
         }
         System.out.println();
      }
   }
   public static void pattern3(int n){
      for(int i = 0; i < n; i++){
         for(int j = 0; j < i+1; j++){
            System.out.print(j+1);
         }
         System.out.println();
      }
   }
   public static void pattern4(int n){
      for(int i = 0; i < n; i++){
         for(int j = 0; j < i+1; j++){
            System.out.print(i+1);
         }
         System.out.println();
      }
   }
   public static void pattern5(int n){
      for(int i = 0; i < n; i++){
         for(int j = i+1; j < n; j++){
            System.out.print("*");
         }
         System.out.println();
      }
   }
   public static void pattern6(int n){
      for(int i = 0; i < n; i++){
         for(int j = i+1; j < n; j++){
            System.out.print(j);
         }
         System.out.println();
      }
   }
   public static void pattern7(int n){
      for(int i = 0; i < n; i++){
         
         for(int j = i+1; j < n; j++){
            System.out.print(" ");
         }
         for(int j = 0; j < i; j++){
            System.out.print("*");
         }
         for(int j = 0; j < i+1; j++){
            System.out.print("*");
         }
         System.out.println();
      }
   }
   public static void pattern8(int n){
      for(int i = 0; i < n; i++){
         
         for(int j = 0; j < i+1; j++){
            System.out.print(" ");
         }
         for(int j = i; j < n; j++){
            System.out.print("*");
         }
         for(int j = i; j < n-1; j++){
            System.out.print("*");
         }
         System.out.println();
      }
   }
   public static void pattern9(int n){
      for(int i = 0; i < n; i++){
         
         for(int j = i; j < n; j++){
            System.out.print(" ");
         }
         for(int j = 0; j < i; j++){
            System.out.print("*");
         }
         for(int j = 0; j < i+1; j++){
            System.out.print("*");
         }
         System.out.println();
      }
      for(int i = 0; i < n; i++){
         
         for(int j = 0; j < i+1; j++){
            System.out.print(" ");
         }
         for(int j = i; j < n; j++){
            System.out.print("*");
         }
         for(int j = i; j < n-1; j++){
            System.out.print("*");
         }
         System.out.println();
      }
   }
   public static void pattern10(int n){
      for(int i = 0; i < n-1; i++){
         
         for(int j = 0; j < i+1; j++){
            System.out.print("*");
         }
         System.out.println();
      }
      for(int i = 0; i < n; i++){
         for(int j = i; j < n; j++){
            System.out.print("*");
         }
         System.out.println();
      }
   }
   public static void pattern11(int n){
      for(int i = 0; i < n; i++){
         int value = (i%2 == 1) ? 1 : 0;
         for(int j = 0; j < i+1; j++){
           System.out.print(value);
           
           if(j < i){
            System.out.print(" ");
           }
           value = 1 - value;
            
         }
         System.out.println();
      }
   }
   public static void pattern12(int n){
      for(int i = 0; i < n; i++){
         
         for(int j = 0; j < i+1; j++){
            System.out.print(j+1);
         }
         for(int j = i; j < n-1; j++){
            System.out.print(" ");
         }
         for(int j = i; j < n-1; j++){
            System.out.print(" ");
         }
         for(int j = 0; j < i+1; j++){
            System.out.print(j+1);
         }
         System.out.println();
      }
   }
   public static void pattern13(int n){
      int count = 1;
      for(int i = 0; i < n; i++){
         for(int j = 0; j < i+1; j++){
            System.out.print(count + " ");
            count++;
         }
         System.out.println();
      }
   }
   public static void pattern14(int n){
      int count = 0;
      for(int i = 0; i < n; i++){
         for(int j = 0; j < i+1; j++){
            System.out.print((char) (count + 'A'));
            count++;
         }
         System.out.println();
      }
   }
   public static void pattern15(int n){
      for(int i = 0; i < n; i++){
         int count = 0;
         for(int j = i; j < n; j++){
            System.out.print((char) (count + 'A'));
            count++;
         }
         System.out.println();
      }
   }
   public static void pattern16(int n){
      for(int i = 0; i < n; i++){
         for(int j = 0; j < i+1; j++){
            System.out.print((char) (i + 'A'));
         }
         System.out.println();
      }
   }
   public static void pattern17(int n){
      for(int i = 0; i < n; i++){
         for(int j = i; j < n; j++){
            System.out.print(" ");
         }
         char c = 'A';
         for(int j = 0; j < i+1; j++){
            System.out.print(c);
            c++;
         }
         c--;
         for(int j = 0; j < i; j++){
            c--;
            System.out.print(c);

         }
         System.out.println();
      }
   }
   public static void pattern18(int n){      
      for(int i = 0; i < n; i++){
         int num = n - i;
         for(int j = 0; j < i+1; j++){            
            System.out.print((char) (num + 'A'));
            num++;
         }
         num--;
         System.out.println();
      }
   }
   public static void pattern19(int n){      
      for(int i = 0; i < n; i++){
         for(int j = i; j < n; j++){            
            System.out.print("*");
         }
         for(int j = 0; j < i; j++){            
            System.out.print(" ");
         }
         for(int j = 0; j < i; j++){            
            System.out.print(" ");
         }
         for(int j = i; j < n; j++){            
            System.out.print("*");
         }
         System.out.println();
      }
      for(int i = 0; i < n; i++){
         for(int j = 0; j < i+1; j++){            
            System.out.print("*");
         }
         for(int j = i; j < n-1; j++){            
            System.out.print(" ");
         }
         for(int j = i; j < n-1; j++){            
            System.out.print(" ");
         }
         for(int j = 0; j < i+1; j++){            
            System.out.print("*");
         }
         System.out.println();
      }
   }
   public static void pattern20(int n){      
      for(int i = 0; i < n-1; i++){
         for(int j = 0; j < i+1; j++){            
            System.out.print("*");
         }
         for(int j = i; j < n-1; j++){            
            System.out.print(" ");
         }
         for(int j = i; j < n; j++){            
            System.out.print(" ");
         }
         for(int j = 0; j < i+1; j++){            
            System.out.print("*");
         }
         System.out.println();
      }
      for(int i = 0; i < n; i++){
         for(int j = i; j < n; j++){            
            System.out.print("*");
         }
         for(int j = 0; j < i; j++){            
            System.out.print(" ");
         }
         for(int j = 0; j < i+1; j++){            
            System.out.print(" ");
         }
         for(int j = i; j < n; j++){            
            System.out.print("*");
         }
         System.out.println();
      }
   }
   public static void pattern21(int n){      
      for(int i = 0; i < n; i++){
         for(int j = 0; j < n; j++){
            if(j == 0 || j == n-1 || i == 0 || i == n-1){
               System.out.print("*");
            }
            else{
               System.out.print(" ");
            }
         }
         System.out.println();
      }
   }
   public static void pattern22(int n){
      for(int i = 0; i < 2*n-1; i++){
         for(int j = 0; j < 2*n-1; j++){
            int top = i;
            int left = j;
            int right = (2*n-2) - j;
            int down = (2*n-2) - i;
            System.out.print(n - Math.min(Math.min(top, left), Math.min(right, down)));
         }
         System.out.println();

      }
   }

   public static void main(String[] var0) {
      pattern22(4);
   }
}
