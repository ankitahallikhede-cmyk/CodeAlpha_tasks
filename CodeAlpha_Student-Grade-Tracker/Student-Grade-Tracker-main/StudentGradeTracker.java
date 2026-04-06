import java.util.*;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();
        ArrayList<String> grades = new ArrayList<>();
        System.out.println("****************************");
        System.out.println("   STUDENT GRADE TRACKER   ");
        System.out.println("****************************");

System.out.print("Enter number of students: ");
        
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++) {

    System.out.print("Enter student name: ");
    String name = sc.nextLine();

    System.out.print("Enter marks: ");
int mark = sc.nextInt();
sc.nextLine();

// validation
while(mark < 0 || mark > 100)
{
    System.out.print("Enter valid marks (0-100): ");
    mark = sc.nextInt();
    sc.nextLine();
}
    String grade;

if(mark >= 90)
    grade = "A";
else if(mark >= 75)
    grade = "B";
else if(mark >= 50)
    grade = "C";
else
    grade = "F";

grades.add(grade);
    names.add(name);
    marks.add(mark);
}

    int sum = 0;
int highest = marks.get(0);
int lowest = marks.get(0);

for(int m : marks)
{
    sum += m;

    if(m > highest)
        highest = m;

    if(m < lowest)
        lowest = m;
}

double average = (double) sum / n;
int topIndex = marks.indexOf(highest);
String topStudent = names.get(topIndex);
System.out.println("Lowest Marks = " + lowest);
System.out.println("Top Student = " + topStudent);
System.out.println("\n----- Student Report -----");

for(int i = 0; i < n; i++)
{
    System.out.println(names.get(i) + 
                       " : " + marks.get(i) + 
                       " Grade = " + grades.get(i));
}

System.out.println("\nAverage Marks = " + average);
System.out.println("Highest Marks = " + highest);
System.out.println("Lowest Marks = " + lowest);

sc.close();
    }
}