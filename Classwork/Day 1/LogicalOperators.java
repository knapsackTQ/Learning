public class LogicalOperators {
    public static void main(String[] args) {
        //Create Boolean Variables for hasRegistration and hasPaidFees Display if Student can attend exam using &&
        boolean hasRegistration = false;
        boolean hasPaidFees = true;
        if (hasRegistration == true && hasPaidFees == true) {
            System.out.println("Student Can attend Exam");
        }
        else {
            System.out.println("Student cannot attend exam");
        }
        
    }
    
}
