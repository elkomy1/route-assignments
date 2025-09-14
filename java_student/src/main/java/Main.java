import java.util.Scanner;


public class Main {

    public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            students student[] = new students[3];

            for(int i=0;i<student.length;i++){


                student[i]=new students();
                System.out.println("enter student information");


                System.out.println("enter the name:");
                student[i].name=sc.nextLine();
                System.out.println("enter the id");
                student[i].id= sc.nextInt();
                System.out.println("enter the grade1 ");
                student[i].grade1=sc.nextFloat();
                System.out.println("enter the grade2 ");
                student[i].grade2=sc.nextFloat();
                System.out.println("enter the grade3 ");
                student[i].grade3=sc.nextFloat();

                sc.nextLine();


            }

            for(int i=0;i<student.length;i++){

                student[i].dispaly_info();
            }



    }
}
