package ExSetGenerics;

import java.util.Objects;
import java.util.Set;

public class Instructor {
    private Set<Integer>courseA;
    private Set<Integer>courseB;
    private Set<Integer>courseC;

    public Instructor() {
    }

    public Instructor(Set<Integer> courseA, Set<Integer> courseB, Set<Integer> courseC) {
        this.courseA = courseA;
        this.courseB = courseB;
        this.courseC = courseC;
    }

    public Set<Integer> getCourseA() {
        return courseA;
    }

    public void setCourseA(Set<Integer> courseA) {
        this.courseA = courseA;
    }

    public Set<Integer> getCourseB() {
        return courseB;
    }

    public void setCourseB(Set<Integer> courseB) {
        this.courseB = courseB;
    }

    public Set<Integer> getCourseC() {
        return courseC;
    }

    public void setCourseC(Set<Integer> courseC) {
        this.courseC = courseC;
    }

    public long totalStudents(){
        courseA.removeAll(courseB);
        courseA.removeAll(courseC);
        courseB.removeAll(courseA);
        courseB.removeAll(courseC);
        courseC.removeAll(courseA);
        courseC.removeAll(courseB);
        return courseA.size() +courseB.size()+courseC.size();
    }
}
