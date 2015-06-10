package com.kempf.uva12342;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static double[] brackets;

	static {
		brackets = new double[ 3 ];

		brackets[0] = 300000.0 * 0.1;
		brackets[1] = brackets[0] + 400000.0 * 0.15;
		brackets[2] = brackets[1] + 300000.0 * 0.2;
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 1; i <= cases; ++i ) {
			irsIt( i, reader.nextInt(), buffer );
		}

		System.out.print( buffer );
	}

	private void irsIt( int caseId, int income, StringBuilder buffer ) {
		int tax = calcTax( income );

		if ( tax > 0 && tax < 2000 ) {
			tax = 2000;
		}

		buffer.append( "Case " ).append( caseId ).append( ": " ).append( tax ).append( '\n' );
	}

	private int calcTax( int income ) {
		if ( income <= 180000 ) {
			return 0;
		} else if ( income > 180000 && income <= 480000 ) {
			return (int) Math.ceil( (double) ( income - 180000 ) * .1 );
		} else if ( income > 480000 && income <= 880000 ) {
			return (int) ( Math.ceil( (double) ( income - 480000 ) * .15 ) + brackets[0] );
		} else if ( income > 880000 && income <= 1180000 ) {
			return (int) ( Math.ceil( (double) ( income - 880000 ) * .2 ) + brackets[1] );
		}

		return (int) ( Math.ceil( (double) ( income - 1180000 ) * .25 ) + brackets[2] );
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
