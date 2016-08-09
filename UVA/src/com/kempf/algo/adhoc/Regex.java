package com.kempf.algo.adhoc;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Regex {

	public static void main( String[] args ) {
		String bReg = "^[01]*$";

		System.out.println( "01011101010".matches( bReg ) );
		System.out.println( "11110000f".matches( bReg ) );
		Date q = new Date();
		System.out.println( q.getTime() );
		Date d = new Date( 1467720000000L );
		System.out.println( new SimpleDateFormat( "dd.MM.yyyy" ).format( d ) );
	}
}
