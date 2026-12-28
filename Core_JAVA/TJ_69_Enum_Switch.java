enum Status {
    Running, Failed, Pending, Success;
}

public class TJ_69_Enum_Switch {
    public static void main(String[] args) {
        Status s = Status.Running;
        System.out.println("Display output using switch statement");
        switch (s) {
            case Running:
                System.out.println("Status is Running");
                break;
            case Failed:
                System.out.println("Status is Failed");
                break;
            case Pending:
                System.out.println("Status is Pending");
                break;
            case Success:
                System.out.println("Status is Success");
                break;
            default:
                System.out.println("Unknown Status");
        }

        System.out.println("Display output using if-else statement");
        if (s==Status.Running) {
            System.out.println("Status is Running");
        } else if (s==Status.Failed) {
            System.out.println("Status is Failed");
        } else if (s==Status.Pending) {
            System.out.println("Status is Pending");
        } else if (s==Status.Success) {
            System.out.println("Status is Success");
        } else {
            System.out.println("Unknown Status");
        }
    }

    
    
}
