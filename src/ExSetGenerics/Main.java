package ExSetGenerics;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Instructor alex = new Instructor();
        Set<Integer> courseA = new HashSet<>();
        Set<Integer> courseB = new HashSet<>();
        Set<Integer> courseC = new HashSet<>();
        System.out.print("How many students for course A?");
        Integer studentsA = sc.nextInt();
        for (int i = 0;i<studentsA;i++){
            Integer student = sc.nextInt();
            courseA.add(student);
        }
        alex.setCourseA(courseA);
        System.out.print("How many students for course B?");
        Integer studentsB = sc.nextInt();
        for (int i = 0;i<studentsB;i++){
            Integer student = sc.nextInt();
            courseB.add(student);
        }
        alex.setCourseB(courseB);
        System.out.print("How many students for course C?");
        Integer studentsC = sc.nextInt();
        for (int i = 0;i<studentsC;i++){
            Integer student = sc.nextInt();
            courseC.add(student);
        }
        alex.setCourseC(courseC);
        System.out.println("Total students:"+alex.totalStudents());
    }
}
