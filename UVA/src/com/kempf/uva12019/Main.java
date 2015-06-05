package com.kempf.uva12019;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		GregorianCalendar cal = new GregorianCalendar();
		cal.set( Calendar.YEAR, 2011 );

		for ( int i = 0; i < cases; ++i ) {
			cal.set( Calendar.MONTH, reader.nextInt() - 1 );
			cal.set( Calendar.DATE, reader.nextInt() );

			switch ( cal.get( Calendar.DAY_OF_WEEK ) ) {
				case Calendar.SUNDAY :
					System.out.println( "Sunday" );
					break;
				case Calendar.MONDAY :
					System.out.println( "Monday" );
					break;
				case Calendar.TUESDAY :
					System.out.println( "Tuesday" );
					break;
				case Calendar.WEDNESDAY :
					System.out.println( "Wednesday" );
					break;
				case Calendar.THURSDAY :
					System.out.println( "Thursday" );
					break;
				case Calendar.FRIDAY :
					System.out.println( "Friday" );
					break;
				case Calendar.SATURDAY :
					System.out.println( "Saturday" );
					break;
			}
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
