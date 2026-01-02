package com.cg.packages;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DatePrograms {

	public static void main(String[] args) {
		Date d=new Date();
		SimpleDateFormat f1=new SimpleDateFormat("dd/MM/yyyy");
		System.out.println(f1.format(d));
		SimpleDateFormat f2=new SimpleDateFormat("EEEE,MMMMdd,yyyy");
		System.out.println(f2.format(d));
		SimpleDateFormat f3=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		System.out.println(f3.format(d));
		SimpleDateFormat f4=new SimpleDateFormat("hh:mm:a");
		System.out.println(f4.format(d));
		SimpleDateFormat f5=new SimpleDateFormat("yyyy-MM-dd'T' HH:mm:ssz");
		System.out.println(f5.format(d));
		
		// TODO Auto-generated method stub

	}

}
