package cafe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

//카페 주문 정산 프로그램
/*
O1001,최지우,A,2,4500.0,Y
O1002,김서연,L,1,5200.0,N
O1003,박하준,D,3,3800.0,Y
*/
//입력data : 주문번호,고객명,메뉴코드,수량,단가,포장여부
//출력     : 주문번호,고객명,메뉴명,주문금액,포장비,최종금액,포장상태

//주문금액 = 수량 * 단가
//포장비   = 포장여부가 Y이면 주문금액의 3%, N이면 0원
//최종금액 = 주문금액 + 포장비
//메뉴명   = A:아메리카노, L:라떼, T:차, D:디저트
//포장상태 = Y:포장, N:매장

//금액은 소수이하 두자리로 반올림
//모든 기능은 class에 구현한다.

class CafeVo {
	// 입력data : 주문번호, 고객명, 메뉴코드, 수량, 단가, 포장여부
	// num, name, menuCode, amount, price, packed
	// 출력 : 주문번호, 고객명, 메뉴명, 주문금액, 포장비, 최종금액, 포장상태
	// num, name, menuName, ordKum, packMoney, kum, packedName

	private String num;
	private String name;
	private char menuCode;
	private int amount;
	private double price;
	private char packed;

	private String menuName;
	private double ordKum;
	private double packMoney;
	private double kum;
	private String packedName;

	// 생성자
	public CafeVo(String num, String name, char menuCode, int amount, double price, char packed) {
		this.num = num;
		this.name = name;
		this.menuCode = menuCode;
		this.amount = amount;
		this.price = price;
		this.packed = packed;
	}

	// getter/setter
	public String getNum() {
		return num;
	}
	public double getKum() {
		return kum;
	}
	public void setKum(double kum) {
		this.kum = kum;
	}
	public void setNum(String num) {
		this.num = num;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public char getMenuCode() {
		return menuCode;
	}
	public void setMenuCode(char menuCode) {
		this.menuCode = menuCode;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public char getPacked() {
		return packed;
	}
	public void setPacked(char packed) {
		this.packed = packed;
	}
	public String getMenuName() {
		return menuName;
	}
	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}
	public double getOrdKum() {
		return ordKum;
	}
	public void setOrdKum(double ordKum) {
		this.ordKum = ordKum;
	}
	public double getPackMoney() {
		return packMoney;
	}
	public void setPackMoney(double packMoney) {
		this.packMoney = packMoney;
	}
	public String getPackedName() {
		return packedName;
	}
	public void setPackedName(String packedName) {
		this.packedName = packedName;
	}
	// toString

	@Override
	public String toString() {
		return "결과\n번호: " + num 
				+ "\n이름: " + name 
				+ "\n메뉴코드: " + menuCode 
				+ "\n수량: " + amount 
				+ "\n가격: "	+ price 
				+ "\n포장여부: " + packed 
				+ "\n메뉴이름: " + menuName 
				+ "\n주문금액: " + ordKum 
				+ "\n포장금액: " + packMoney 
				+ "\n매장/포장: " + packedName 
				+ "\n";
	}
}

class CafeOrder implements Ipo {

	List<CafeVo> cafeList = new ArrayList<>();

	@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		
		System.out.println("입력 주문번호, 고객명, 메뉴코드, 수량, 단가, 포장여부");
		int i = 0;
		while (true) {
			String line = in.nextLine();
			if (line.isEmpty()) {
				break;
			}
			
			String [] li = line.trim().split(",");
			
			String num = li[0].trim();
			String name = li[1].trim();
			char menuCode = li[2].toUpperCase().charAt(0);
			int amount = Integer.parseInt(li[3].trim());
			double price = Double.parseDouble(li[4].trim());
			char packed = li[5].toUpperCase().charAt(0);
			
			CafeVo cafeVo = new CafeVo(num, name, menuCode, amount, price, packed);
					
			cafeList.add(cafeVo);
//			System.out.println(cafeList.get(i));
			i++;
		}
	}

	@Override
	public void process() {
		for (int i = 0; i < cafeList.size(); i++) {
			CafeVo vo = cafeList.get(i);
			
			// 주문 금액 = 수량 * 단가
			vo.setOrdKum( vo.getAmount() * vo.getPrice() );
			
			//포장비   = 포장여부가 Y이면 주문금액의 3%, N이면 0원
			if(vo.getPacked() == 'Y') {
				vo.setPackMoney( vo.getOrdKum() * 0.03);
			} else {
				vo.setPackMoney(0);
			}
			//최종금액 = 주문금액 + 포장비
			vo.setKum( vo.getOrdKum() + vo.getPackMoney() );
			
			//메뉴명   = A:아메리카노, L:라떼, T:차, D:디저트
			switch(vo.getMenuCode()) {
			case 'A': vo.setMenuName("아메리카노"); break; 
			case 'L': vo.setMenuName("라떼"); break; 
			case 'T': vo.setMenuName("차"); break; 
			case 'D': vo.setMenuName("디저트"); break; 
			}
			Map<Character, String> map = new HashMap<>();
			map.put('A', "아메리카노");
			map.put('L', "라떼");
			map.put('T', "차");
			map.put('D', "디저트");
			
			
			//포장상태 = Y:포장, N:매장
			switch(vo.getPacked()) {
			case 'Y': vo.setPackedName("포장"); break;
			case 'N': vo.setPackedName("매장"); break;
			}
		}
		
	}

	@Override
	public void output() {
		String header = "주문번호 고객명 메뉴명   주문금액   포장비   최종금액   포장상태";
		System.out.println(header);
		
		String format = "%-5s   %s %s   %.2f   %.2f   %.2f   %s";
		
		for (CafeVo v : cafeList) {
			String num = v.getNum();
			String name = v.getName();
			String menuName = v.getMenuName();
			double ordKum = v.getOrdKum();
			double packMoney = v.getPackMoney();
			double kum = v.getKum();
			String packName = v.getPackedName();

			
			
			System.out.printf(format, num, name,menuName,ordKum,packMoney,kum,packName);
			System.out.println();
//			System.out.println(cafeVo);
		}
		
	}

}

interface Ipo {
	void input();

	void process();

	void output();
}

public class TestCafe {

	public static void main(String[] args) {

		CafeOrder cafeOrder = new CafeOrder();
		cafeOrder.input();
		cafeOrder.process();
		cafeOrder.output();

	}

}
