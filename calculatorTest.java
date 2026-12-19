public class calculatorTest {
    public static void main(String[] args) {
        
        if(new calculator().add(2, 3) == 5){
            System.out.println("Addition test passed");
        } else {
            throw new AssertionError("Addition test failed");
        }
        if(new calculator().subtract(5, 3) == 2){
            System.out.println("Subtraction test passed");
        } else {
            throw new AssertionError("Substraction test failed");
        }
        if(new calculator().multiply(2, 3) == 6){
            System.out.println("Multiplication test passed");
        } else {
            throw new AssertionError("Multiplication test failed");
        }
        if(new calculator().divide(6, 3) == 2){
            System.out.println("Division test passed");
        } else {
            throw new AssertionError("Division test failed");
        }
        






    }
}
