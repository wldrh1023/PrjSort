package sort;

import java.util.Arrays;

class Student implements Comparable{
	private int sno;

	public Student(int sno) {
		this.sno = sno;
	}

	@Override
	public String toString() {
		return "Student [sno=" + sno + "]";
	}
	
	@Override
	public int compareTo(Object a) {
		Student s = (Student) a;
		return s.sno - this.sno;
	}
}

public class TestClassArraySort {

	public static void main(String[] args) {
		
		Student [] studArr = new Student[] {
			new Student(15), new Student(65), new Student(75), 
			new Student(4), new Student(17), new Student(35), 
			new Student(2), new Student(12), new Student(95), 
			new Student(15), new Student(55), new Student(10), 
		};
		
		dispArr(studArr);
		Arrays.sort(studArr);
		dispArr(studArr);
		System.out.println();
		
	}

	private static void dispArr(Student[] studArr) {
		for (Student student : studArr) {
			System.out.print(student + " ");
		}
		System.out.println();
	}

}
