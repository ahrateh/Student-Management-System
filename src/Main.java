import java.util.Scanner;

class Main{
    void main(){
        Scanner input = new Scanner(System.in);
        int n,x;
        System.out.print("Enter Number of Student : ");
        n = input.nextInt();
        Student[] st = new Student[n];
        for (int i = 0 ; i < n ; i++){
            st[i] = new Student();
            st[i].insert();
        }
        do{
            System.out.println("_._._._._._._._._._._._._._._._._._._._._._");
            System.out.println("\t\tStudent Management System");
            System.out.println("--------------------------------------------");
            System.out.println("1. Display Students");
            System.out.println("2. Calculate Average Grade");
            System.out.println("3. Find Highest Grade");
            System.out.println("4. Search Student by ID");
            System.out.println("5. Count Passed and Failed Students");
            System.out.println("0. Exit");
            System.out.println("_._._._._._._._._._._._._._._._._._._._._._");
            x = input.nextInt();
            if (x == 1){
                for(int i = 0 ; i < n ; i++){
                    for(int j = i + 1 ; j < n ; j++){
                        if(st[i].finalGrade < st[j].finalGrade){
                            Student temp = st[i];
                            st[i] = st[j];
                            st[j] = temp;
                        }
                    }
                }
                for (int i = 0 ; i < n ; i++){
                    System.out.println("--------------------( " + (i+1) + " )--------------------");
                    st[i].display();
                }
            }
            else if (x == 2) {
                double avg = 0;
                for (int i = 0 ; i < n ; i++){
                    avg += st[i].finalGrade;
                }
                System.out.println("Average Grade of Student : " + (avg / n ));
            }
            else if (x == 3){
                double max = 0;
                int index = 0;
                for (int i = 0 ; i < n ; i++){
                    if(st[i].finalGrade > max){
                        max = st[i].finalGrade;
                        index = i;
                    }
                }
                st[index].display();
            }
            else if(x == 4){
                int id;
                boolean flag = true;
                System.out.print("Enter Student ID : ");
                id = input.nextInt();
                for (int i = 0 ; i < n ; i++){
                    if(id == st[i].getID()){
                        st[i].display();
                        flag = false;
                    }
                }
                if(flag){
                    System.out.println("Student not found");
                }
            }
            else if(x == 5){
                int passed = 0;
                int failed = 0;
                for (int i = 0 ; i < n ; i++){
                    if(st[i].finalGrade >= 50){
                        passed++;
                    }
                    else{
                        failed++;
                    }
                }
                System.out.println("Number of Passed Students : " +  passed);
                System.out.println("Number of Failed Students : " +  failed);
            }

        }while(x != 0);

    }
}
