package com.kempf.uva855;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Corner[] cs = new Corner[ 50000 ];

		for ( int i = 0; i < cases; ++i ) {
			int S = reader.nextInt(); //rows
			int A = reader.nextInt(); //cols
			int F = reader.nextInt();

			int[] s = new int[ F ];
			int[] a = new int[ F ];
			for ( int j = 0; j < F; ++j ) {
				s[j] = reader.nextInt();
				a[j] = reader.nextInt();
			}

			Arrays.sort( a );
			Arrays.sort( s );
			int j = F / 2;
			if ( F % 2 == 0 ) {
				--j;
			}
			Corner ans = new Corner( s[j], a[j] );

			System.out.println( ans );
		}
	}

	private void meet( int F, int S, int A, Corner[] cs, Corner nw, Corner se ) {
		int best = Integer.MAX_VALUE;
		Corner meet = cs[0];

		for ( int s = nw.s; s <= se.s; ++s ) {
			for ( int a = nw.a; a <= se.a; ++a ) {
				Corner possibleMeet = new Corner( s, a );
				int totalD = 0;

				for ( int i = 0; i < F; ++i ) {
					totalD += cs[i].dist( possibleMeet );
				}

				if ( totalD < best ) {
					meet = possibleMeet;
					best = totalD;
				}
			}
		}

		System.out.println( meet );
	}

	private static class Corner {
		private int s;
		private int a;

		public Corner( int s, int a ) {
			this.s = s;
			this.a = a;
		}

		@Override
		public String toString() {
			return String.format( "(Street: %d, Avenue: %d)", s, a );
		}

		public int dist( Corner other ) {
			return Math.abs( other.s - this.s ) + Math.abs( other.a - this.a );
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
