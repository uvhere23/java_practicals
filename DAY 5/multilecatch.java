public class multilecatch {
   public static void main(String[] args) {
    try{
        int[] values = {10, 20};
        System.out.println(values[5]);
    } catch (ArrayIndexOutOfBoundsException e){
        System.out.println("Error: Array index is out of bound");
    }
    catch (ArithmeticException e){
        System.out.println("cannot divide by zero");
    }
    catch (Exception e){
        System.out.println("something went wrong");
    }
   } 
}
