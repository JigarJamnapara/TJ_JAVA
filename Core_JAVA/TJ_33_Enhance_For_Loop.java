class Student{
    int rollno;
    String name;
    int marks;

}

public class TJ_33_Enhance_For_Loop{
    public static void main(String[] args) {
         Student s1 = new Student();
        s1.rollno=1;
        s1.name="John";
        s1.marks=88;

         Student s2 = new Student();
        s2.rollno=2;
        s2.name="Jack";
        s2.marks=85;

         Student s3 = new Student();
        s3.rollno=3;
        s3.name="Nicks";
        s3.marks=80;

        Student students[] = new Student[3];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;

        for(Student stud : students){
            System.out.print(stud.name + " : " + stud.rollno + " : " + stud.marks );
        }

        System.out.println("------------------------");
        int nums[] = new int[4];
        nums[0] = 4;
        nums[1] = 8;
        nums[2] = 3;
        nums[3] = 9;

        for (int n : nums){
            System.out.println(n);
        }

        
    }
}
