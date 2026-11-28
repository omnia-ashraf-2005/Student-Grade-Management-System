import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   static Scanner input = new Scanner(System.in);

  static   String[] names = new String[5];
  static   int[][] grades = new int[5][3];

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it

                inputStudents();

                int choice;

                do {
                    System.out.println("\n===== Main Menu =====");
                    System.out.println("1. Show All Students names");
                    System.out.println("2. Show all Students grades");
                    System.out.println("3. Search Student by name");
                    System.out.println("4. Count Passed Students");
                    System.out.println("5. Display Average");
                    System.out.println("6. Display Highest Grade");
                    System.out.println("0. Exit");

                    System.out.print("Enter your choice: ");
                    choice = input.nextInt();


                    switch (choice) {

                        case 1:
                            showNames(names);
                            break;

                        case 2:
                            showGrades(grades);
                            break;

                        case 3:
                            searchStudent();
                            break;

                        case 4:
                            countPassedStudents();
                            break;

                        case 5:
                            displayAverage();
                            break;



                        case 0:
                            System.out.println("Goodbye!");
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }

                } while (choice != 0);
            }
            public static void inputStudents(){
                 for (int i=0;i<5;i++){
                     System.out.print( "enter studant name: "   );
                    names[i]=input.nextLine();
                    for(int j=0;j<3;j++){
                        System.out.print("enter grade: ");
                        grades[i][j]= input.nextInt();
                        input.nextLine();
                    }
                 }
            }
            public static void showNames(String[] names){
                 for (int i=0;i<5;i++){
                     System.out.println(names[i]);
                 }
            }
            public static void showGrades(int[][] grades){
                 for(int i=0;i<5;i++){
                     System.out.println("studant name: "+names[i]);
                     for (int j=0;j<3;j++){
                         System.out.println( "subject "+(j+1) +"."+ grades[i][j] +" " );
                     }
                     System.out.println();
                 }
            }
            public static void searchStudent(){
                System.out.print( "enter studant name: ");
                String name=input.nextLine();
               boolean flag=false;
                for(int i=0;i<5;i++){
                    if(names[i]==name)
                        System.out.println("student: "+names[i]);
                    for(int j=0;j<3;j++){
                        System.out.println("subject "+(j+1)+"."+grades[i][j]);

                    }
                    flag=true;
                    break;


                }
                if(flag==false)
                    System.out.println("student not found");
            }
            public static void countPassedStudents(){
                int count=0;
                for(int i=0;i<5;i++){
                    int total=0;
                    for (int j=0;j<3;j++){
                        total+=grades[i][j];
                    }
                    double avrage=total/3.0;
                    if(avrage>=50)
                        count++;
                }
                System.out.println("passed student: "+ count);
            }
    public static void displayAverage(){

        for(int i=0;i<3;i++){
            int total=0;
            for (int j=0;j<5;j++){
                total+=grades[j][i];
            }
            double avrage=total/5.0;
            System.out.println("subject: "+(i+1)+"average"+avrage);


        }

    }

        }


            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.


