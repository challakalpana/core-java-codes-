package com.pack1;
/*
public class Student {
	static int s1marks = 68;
	static int s2marks = 78;
	int s3marks;
	int s4marks;
	int s5marks;
	public static void main(String[] args) {
		Student k=new Student();
		k.s3marks=89;
		k.s4marks = 87;
		k.s5marks =89;
		float result = (s1marks+s2marks+k.s3marks+k.s4marks+k.s5marks)/5;
		System.out.println(result);
	}

}*/

public class Student {
     double s1Percentage;
     double s2Percentage;
     double s3Percentage;
     double totalAveragePercentage;
    
     // Instance method 
     public double calculateSubject1Percentage(double marks, double maxMarks) {
         s1Percentage = (marks / maxMarks) * 100;
         
         return s1Percentage;
     }
     public double calculateSubject2Percentage(double marks, double maxMarks) {
         s2Percentage = (marks / maxMarks) * 100;
         return s2Percentage;
     }
     public double calculateSubject3Percentage(double marks, double maxMarks) {
         s3Percentage = (marks / maxMarks) * 100;
         return s3Percentage;
     }

     // Method to calculate total average percentage
     public void calculateTotalAveragePercentage() {
         totalAveragePercentage = (s1Percentage + s2Percentage + s3Percentage) / 3;
     }

     // Method to display percentages
     public void display() {
         System.out.println("Subject 1 Percentage: " + s1Percentage + "%");
         System.out.println("Subject 2 Percentage: " + s2Percentage + "%");
         System.out.println("Subject 3 Percentage: " + s3Percentage + "%");
         System.out.println("Total Average Percentage: " + totalAveragePercentage + "%");
     }

    // Static method to calculate percentage
    public static double calculatePercentageStatic(double marks, double maxMarks) {
        return (marks / maxMarks) * 100;
    }

    // Static method to calculate average percentage
    public static double calculateAveragePercentageStatic(double s1Marks, double s2Marks, double s3Marks, double maxMarks) {
        return ((s1Marks + s2Marks + s3Marks) / (3 * maxMarks)) * 100;
    }

    

    public static void main(String[] args) {
        Student student = new Student();
        double maxMarks = 100;

        double s1Marks = 80;
        double s2Marks = 90;
        double s3Marks = 85;

        // Using static methods
        double sub1per = calculatePercentageStatic(s1Marks, maxMarks);
        double sub2per = calculatePercentageStatic(s2Marks, maxMarks);
        double sub3per = calculatePercentageStatic(s3Marks, maxMarks);
        double totalAveragePercentageStatic = calculateAveragePercentageStatic(s1Marks, s2Marks, s3Marks, maxMarks);

        System.out.println("Using Static Methods:");
        System.out.println("Subject 1 Percentage: " + sub1per + "%");
        System.out.println("Subject 2 Percentage: " + sub2per + "%");
        System.out.println("Subject 3 Percentage: " + sub3per + "%");
        System.out.println("Total Average Percentage: " + totalAveragePercentageStatic + "%");
        

        // Using instance methods
        student.calculateSubject1Percentage(sub1per, maxMarks);
        student.calculateSubject2Percentage(sub2per, maxMarks);
        student.calculateSubject3Percentage(sub3per, maxMarks);
        student.calculateTotalAveragePercentage();

        System.out.println("Using Instance Methods:");
        student.display();
    }
}


