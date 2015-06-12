package com.kempf.uva457;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			int[] DNA = new int[ 10 ];

			for ( int j = 0; j < 10; ++j ) {
				DNA[j] = reader.nextInt();
			}

			simulate( DNA );
		}
	}

	private int[] getInitialDensity() {
		int[] density = new int[ 40 ];
		density[19] = 1;
		return density;

	}

	private void simulate( int[] DNA ) {
		int[] density = getInitialDensity();
		StringBuilder buffer = new StringBuilder( 2048 );

		for ( int day = 0; day < 50; ++day ) {
			appendDaysDishes( density, buffer );
			int[] nextDay = new int[ 40 ];
			
			for ( int dish = 0; dish < density.length; ++dish ) {
				int dens = density[dish];
				dens += dish - 1 >= 0 ? density[dish - 1] : 0;
				dens += dish + 1 < 40 ? density[dish + 1] : 0;

				nextDay[dish] = DNA[dens];
			}

			density = nextDay;
		}

		System.out.print( buffer );
	}

	private void appendDaysDishes( int[] density, StringBuilder buffer ) {
		for ( int i = 0; i < density.length; ++i ) {
			switch ( density[i] ) {
				case 0 :
					buffer.append( ' ' );
					break;
				case 1 :
					buffer.append( '.' );
					break;
				case 2 :
					buffer.append( 'x' );
					break;
				case 3 :
					buffer.append( 'W' );
			}
		}

		buffer.append( '\n' );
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
