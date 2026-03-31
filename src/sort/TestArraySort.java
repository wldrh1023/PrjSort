package sort;

import java.util.Arrays;
import java.util.Collections;

public class TestArraySort {

	public static void main(String[] args) {

		// 정렬 : Sort
		// int []은 람다식 사용 불가
		int[] arr1 = new int[] { 1, 5, 3, 2, 4 };
		Arrays.sort(arr1); // 오름차순은 가능 내림차순은 Integer 써야함
//		Arrays.sort(arr1, (a, b) -> b-a); // int 타입안됨 -> Integer로 변환
		System.out.println(Arrays.toString(arr1));
		System.out.println();

		Integer[] arr2 = new Integer[] { 1, 5, 3, 2, 4 }; // Integer는 둘다 람다식 사용가능
		Arrays.sort(arr2, (a, b) -> b - a);
		System.out.println(Arrays.toString(arr2));
		System.out.println();

		Double[] arr3 = { 12.3, 3.8, 2.145, 16.8, 12.34 };
//		Arrays.sort(arr3, (a, b) -> b-a); // double은 람다식 안됨
		Arrays.sort(arr3, Collections.reverseOrder()); // Collections.reverseOrder 로 내림차순 정렬
		System.out.println(Arrays.toString(arr3));
		System.out.println();

		String[] names = { "유진", "카리나", "윈터", "가을", "이서" };
		System.out.println(Arrays.toString(names));
		Arrays.sort(names, (a, b) -> a.compareTo(b)); // String은 compareTo로 비교
		System.out.println(Arrays.toString(names));
		Arrays.sort(names, (a, b) -> b.compareTo(a));
		System.out.println(Arrays.toString(names));
	}
}
