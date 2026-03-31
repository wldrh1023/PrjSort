package sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Member {
	private int num;

	public Member(int num) {
		this.num = num;
	}

	@Override
	public String toString() {
		return "Member [num=" + num + "]";
	}

	public int getNum() {
		return num;
	}

}

public class TestClassArrayListSort {

	public static void main(String[] args) {

		// ArrayList 는 생성자를 통해 초기값을 설정
//		ArrayList<Member> mList = new ArrayList<>(   : Java 8 이하
//			Arrays.asList(
//					new Member(13), new Member(15), new Member(15),
//					new Member(5), new Member(1), new Member(7)
//					)
//			
//		);

		List<Member> mList = new ArrayList<>(
				List.of(new Member(13), new Member(15), new Member(15), new Member(5), new Member(1), new Member(7))

		);
		dispList(mList);
		line();
		
		Comparator<Member> compAsc = new Comparator<Member>() {
			
			@Override
			public int compare(Member a, Member b) {
				return a.getNum() - b.getNum();
			}
		};

		Collections.sort(mList, compAsc);
		dispList(mList);
		line();
		
		Collections.sort(mList, new Comparator<Member>() {

			@Override
			public int compare(Member o1, Member o2) {
				return o2.getNum() - o1.getNum();
			}
		});
		dispList(mList);
		line();
		
		Collections.sort( mList, (a, b) -> b.getNum() - a.getNum());
		dispList(mList);
		line();

	}

	private static void line() {
		System.out.println("===========================================");
		
	}

	private static void dispList(List<Member> mList) {
		for (Member member : mList) {
			System.out.println( member + " " );
		}
		System.out.println();
	}

}
