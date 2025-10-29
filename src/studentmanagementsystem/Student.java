package studentmanagementsystem; 

import java.util.ArrayList;
import java.util.Collections; 

public class Student {
    

    private String name;
    private ArrayList<Integer> grades;


    public Student(String name) {
        this.name = name; 
                         
        
        this.grades = new ArrayList<>(); 
    }



    public String getName() {
        return this.name;
    }

  
    public void addGrade(int grade) {
        if (grade >= 0 && grade <= 100) {
            this.grades.add(grade);
        }
    }


    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0; 
        }

        int sum = 0;
        for (int grade : grades) { 
            sum += grade;
        }
        
        
        return (double) sum / grades.size(); 
    }


    public int getHighestGrade() {
        if (grades.isEmpty()) {
            return 0;
        }
        return Collections.max(grades); // ArrayList එකක max එක හොයන ලේසිම විදිහ
    }

   
    public int getLowestGrade() {
        if (grades.isEmpty()) {
            return 0;
        }
        return Collections.min(grades); // ArrayList එකක min එක හොයන ලේසිම විදිහ
    }
    
  
    public void printReport() {
        System.out.println("--- Report for: " + this.name + " ---");
        if (grades.isEmpty()) {
            System.out.println("No grades entered for this student.");
        } else {
            System.out.println("All Grades: " + grades.toString()); // [90, 80, 75]
            System.out.printf("Average Grade: %.2f\n", getAverageGrade()); // දශමස්ථාන 2කට
            System.out.println("Highest Grade: " + getHighestGrade());
            System.out.println("Lowest Grade:  " + getLowestGrade());
        }
        System.out.println("------------------------------------");
    }
}