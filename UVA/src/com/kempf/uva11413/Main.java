package com.kempf.uva11413;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			int conveyerVessels = reader.nextInt();
			int containers = reader.nextInt();

			int[] vess = new int[ conveyerVessels ];
			int total = 0;
			for ( int i = 0; i < conveyerVessels; ++i ) {
				vess[i] = reader.nextInt();
				total += vess[i];
			}

			fill( vess, containers, total );
		}
	}

	private void fill( int[] vess, int containers, int total ) {
		int left = 0;
		int right = total;
		int ans = Integer.MAX_VALUE;

		while ( left < right ) {
			int mid = ( left + right ) / 2;

			if ( ( left + right ) % 2 != 0 ) {
				++mid;
			}
			
			boolean filledMid = canFill( mid, containers, vess );
			boolean filledMidLess1 = canFill( mid - 1, containers, vess );

			if ( filledMid && !filledMidLess1 ) {
				ans = mid;
				break;
			} else if ( filledMid ) {
				right = mid;
			} else {
				left = mid;
			}
		}

		System.out.println( ans );
	}

	private boolean canFill( int cap, int containers, int[] vess ) {
		int[] cs = new int[ containers ];
		int cidx = 0;

		for ( int i = 0; i < vess.length; ++i ) {
			if ( cs[cidx] + vess[i] <= cap ) {
				cs[cidx] += vess[i];
			} else {
				++cidx;

				if ( cidx == containers ) {
					return false;
				}

				--i;
			}
		}

		return true;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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
