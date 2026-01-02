package com.cg.packages;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Scanner;

public class Program1 {

	public static void main(String[] args) {
//		Date d=new Date();
//		System.out.println(d.getDate());
//		System.out.println(d.getDay());
//		System.out.println(d.getMinutes());
//		System.out.println(d.getMonth());
//		System.out.println(d.getSeconds());
//		System.out.println(d.getTime());
//		System.out.println(d.getYear());
		LocalDate date= LocalDate.now();
		System.out.println(date);
		LocalDateTime dt=LocalDateTime.now();
		System.out.println(dt);
		Date d=new Date();
		System.out.println(d);
		
		
		// TODO Auto-generated method stub

	}

}
