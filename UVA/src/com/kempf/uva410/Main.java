package com.kempf.uva410;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int centrifuges;
		int setId = 1;

		while ( ( centrifuges = reader.nextInt() ) != -1 ) {
			System.out.println( String.format( "Set #%d", setId ) );
			++setId;
			int specimens = reader.nextInt();
			int totalWeight = 0;

			int[] weights = new int[ specimens ];
			for ( int i = 0; i < specimens; ++i ) {
				weights[i] = reader.nextInt();
				totalWeight += weights[i];
			}

			Arrays.sort( weights );
			Centrifuge[] cs = new Centrifuge[ centrifuges ];
			for ( int i = 0; i < centrifuges; ++i ) {
				cs[i] = new Centrifuge();
			}
			int cIdx = 0;
			int delta = 1;

			for ( int i = specimens - 1; i >= 0; --i ) {
				cs[cIdx].addSpecimen( weights[i] );

				if ( cIdx == centrifuges - 1 && delta == 1 ) {
					delta = -1;
				} else {
					cIdx += delta;
				}
			}

			calcImbalance( cs, (double) totalWeight / (double) centrifuges );
		}
	}

	private void calcImbalance( Centrifuge[] cs, double average ) {
		double imbalance = 0.0;
		int cIdx = 0;

		for ( Centrifuge c : cs ) {
			imbalance += Math.abs( c.getWeight() - average );

			if ( c.getWeight() == 0 ) {
				System.out.println( String.format( " %d:", cIdx++ ) );
			} else {
				System.out.println( String.format( " %d: %s", cIdx++, c.toString() ) );
			}
		}

		System.out.println( String.format( "IMBALANCE = %.5f", imbalance ) );
		System.out.println();
	}

	private static class Centrifuge {
		private static final int EMPTY = -1;

		private int ch1 = EMPTY;
		private int ch2 = EMPTY;

		public int getWeight() {
			return getWeightForChamber( 1 ) + getWeightForChamber( 2 );
		}

		public String toString() {
			StringBuilder buffer = new StringBuilder( 8 );

			if ( ch1 != EMPTY ) {
				buffer.append( ch1 );
			}

			if ( ch2 != EMPTY ) {
				buffer.append( ' ' ).append( ch2 );
			}

			return buffer.toString();
		}

		public void addSpecimen( int weight ) {
			if ( ch1 == EMPTY ) {
				ch1 = weight;
			} else {
				ch2 = weight;
			}
		}

		private int getWeightForChamber( int c ) {
			int chamber = ch1;
			if ( c == 2 ) {
				chamber = ch2;
			}

			if ( chamber == EMPTY ) {
				return 0;
			}

			return chamber;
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
