import java.util.Scanner;

class Student {
    static int count = 1000;
    final int ID;
    double[] grade = new double[2];
    double finalGrade = 0;
    String name;
    Scanner input = new Scanner(System.in);
    Student(){
        ID = ++count;
    }
    int getID(){
        return ID;
    }
    void insert(){
        System.out.println("==================================================");
        System.out.print("Enter Student Name : ");
        name = input.next();
        System.out.println("--------- Enter Student Grade (0 <= Grade <= 100) ---------");
        for (int i = 0 ; i < 2 ; i++){
            do {
                System.out.print("Enter Subject Grade " + (i + 1) + " : ");
                grade[i] = input.nextInt();
            }while (grade[i] > 100);
            finalGrade += grade[i];
        }
        finalGrade /= 2;
    }
    void avgGrade(){
        if(finalGrade >= 90){
            System.out.println("( Excellent )");
        }
        else if (finalGrade >= 75) {
            System.out.println("( Very Good )");
        }
        else if (finalGrade >= 60) {
            System.out.println("( Pass )");
        }
        else {
            System.out.println("( Fail )");
        }
    }
    void display(){
        System.out.println("Student ID : " + ID);
        System.out.println("Student Name : " + name);
        System.out.println("Student Grade : " + finalGrade);
        avgGrade();
    }

}
