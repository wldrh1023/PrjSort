package testscore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student {

	private int num;
	private int score;
	private int rank;

	public Student(int num, int score) {
		this.num = num;
		this.score = score;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	@Override
	public String toString() {
		return "Student [num=" + num + ", score=" + score + ", rank=" + rank + "]";
	}

}

public class TestRank {

	public static void main(String[] args) {

		List<Student> sList = new ArrayList<>();
		sList.add(new Student(1, 5));
		sList.add(new Student(55, 55));
		sList.add(new Student(2, 46));
		sList.add(new Student(4, 22));
		sList.add(new Student(5, 77));
		sList.add(new Student(333, 77));
		sList.add(new Student(15, 68));
		sList.add(new Student(25, 87));
		dispList(sList);

		// 석차구하기
		// 1. 점수를 기준으로 내림차순 정렬
		Collections.sort(sList, (a, b) -> b.getScore() - a.getScore());
		dispList(sList);

		// 2. 석차 부여
		int rnk = 0;
		sList.get(0).setRank(1);
		for (int i = 1; i < sList.size(); i++) {
			rnk = i + 1;
			if (sList.get(i).getScore() == sList.get(i-1).getScore()) {
				rnk = sList.get(i-1).getRank();
			} else {
				rnk = i + 1;
			}
			sList.get(i).setRank(rnk);
		}
		dispList(sList);

	}

	private static void dispList(List<Student> sList) {
		System.out.println("=======================");
		for (Student student : sList) {

			System.out.println(student);
		}
		System.out.println("=======================");
	}

}
