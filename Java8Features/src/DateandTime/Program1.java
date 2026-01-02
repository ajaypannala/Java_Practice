package DateandTime;

import java.time.LocalDate;

public class Program1 {

	public static void main(String[] args) {
		
		
		// TODO Auto-generated method stub
		LocalDate date=LocalDate.now();
		System.out.println(date);
		System.out.println(date.getDayOfMonth());
		System.out.println(date.getDayOfYear());
		System.out.println(date.getMonth());
		System.out.println(date.getYear());
		System.out.println(date.minusDays(2));
		System.out.println(date.getEra());

	}

}
