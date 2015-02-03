package com.kempf.uva126;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

		}
	}

	private static class Variable {
		
	}
	
	private static class Term implements Comparable<Term> {
		private static final int DEFAULT_CONSTANT = 1;
		private int constant = DEFAULT_CONSTANT;
		
		

		@Override
		public int compareTo( Term arg0 ) {
			// TODO Auto-generated method stub
			return 0;
		}

	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
