package sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class TestArrayListSort {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);

		// 익명클래스를 사용하여 코드부여시 Interface도 new @@@ 가능
		// 람다식보다는 내림차순 오름차순 작성시 사용
		Comparator<Integer> compAsc = new Comparator<Integer>() {

			@Override
			public int compare(Integer a, Integer b) {
				return a-b;
			}
		};
		
		Comparator<Integer> compDesc = new Comparator<Integer>() {

			@Override
			public int compare(Integer a, Integer b) {
				return b-a;
			}
		};
		// 오름차순
		Collections.sort(list, compAsc);
		System.out.println(list);
		line();

		// 내림차순
		Collections.sort(list, compDesc);
		System.out.println(list);
		line();

		// 오름차순 정렬
		disp_list(list); // Arraylist의 요소뽑기
		line();

		// 내림차순 정렬
		
		// 문자열 배열
		ArrayList<String> names = new ArrayList<>();
		names.add("이순신");
		names.add("홍길동");
		names.add("춘시기");
		names.add("매튜롱해리슨");
		
		disp_name(names);
		// Asc
		Collections.sort(names, new Comparator<String>() {

			@Override
			public int compare(String a, String b) {
				return a.compareTo(b);
			}
			
		});
		disp_name(names);
		
		// Desc
		Collections.sort(names, new Comparator<String>() {

			@Override
			public int compare(String a, String b) {
				return b.compareTo(a);
			}
			
		});
		disp_name(names);

	}

	private static void disp_name(ArrayList<String> names) {
		for (String names1 : names) {
			System.out.print(names1 + " ");
		}
		System.out.println();

		
	}

	private static void line() {
		System.out.println("---------------------------");
	} 

	private static void disp_list(ArrayList<Integer> list) {

		for (Integer num : list) {
			System.out.print(num + " ");
		}
		System.out.println();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
