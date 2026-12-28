
package day14;

class rank {
    int empid;
    String name;
    int sub1;
    int sub2;
    int sub3;
    double average;
    int total;
    String grade;

    public rank(int empid, String name,
                int sub1, int sub2, int sub3) {

        this.empid = empid;
        this.name = name;
        this.sub1 = sub1;
        this.sub2 = sub2;
        this.sub3 = sub3;
    }

    void display() {

        total = sub1 + sub2 + sub3;
        average = total / 3.0;

        if (sub1 < 35 || sub2 < 35 || sub3 < 35) {
            grade = "Grade: F";
        }
        else if (average >= 90) {
            grade = "Grade: A";
        }
        else if (average >= 75) {
            grade = "Grade: B";
        }
        else if (average >= 60) {
            grade = "Grade: C";
        }
        else if (average >= 50) {
            grade = "Grade: D";
        }
        else {
            grade = "Grade: F";
        }

        System.out.println(name + " - Total: "
                + total + " - " + grade);
    }
}

public class sturankingsys {

    public static void main(String[] args) {

        rank r = new rank(101, "Arun", 90, 85, 95);
        rank r2 = new rank(102, "Ravi", 80, 75, 90);
        rank r3 = new rank(103, "Kavin", 95, 34, 85);

        r.display();
        r2.display();
        r3.display();

        rank[] students = {r, r2, r3};

        // Find Maximum Total

        int max = -1;

        for (rank s : students) {

            if (!s.grade.equals("Grade: F") && s.total > max) {
                max = s.total;
            }
        }

        // Display Top Scorers

        System.out.println("\nTop Scorers:");

        for (rank s : students) {

            if (!s.grade.equals("Grade: F") && s.total == max) {
                System.out.println(s.name);
            }
        }
    }
}
