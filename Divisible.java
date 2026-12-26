class Divisible {
  public static void main(String[] args) {
    int count=0 ;
      for (int i=1; i<=100; i++) {
          if (i % 5 == 0) {
             count++;
          }
       }
       System.out.print("Total number of numbers divisible by 5 between 1 to 100 are " + count) ;
   }
}