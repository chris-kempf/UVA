package com.kempf.uva11201;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static double[] px = new double[] { 12.53, 1.42, 4.68, 5.86, 13.68, 0.69, 1.01, 0.70, 6.25, 0.44, 0.00, 4.97, 3.15, 6.71, 8.68, 2.51,
			0.88, 6.87, 7.98, 4.63, 3.93, 0.9, 0.02, 0.22, 0.9, 0.52 };

	private static char[] cons = "bcdfghjklmnpqrstvwxyz".toCharArray();
	private static char[] vows = "aeiou".toCharArray();

	private int words;
	private double totalSBC;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			compute( reader.readln().trim() );
		}
	}

	private void compute( String word ) {
		words = 0;
		totalSBC = 0.0;

		int N = word.length();
		char[] letters = new char[ N ];
		letters[0] = word.charAt( 0 );
		backtrack( letters, 1, N );

		double avg = totalSBC / words;
		double curSBC = sbc( word.toCharArray() );

		if ( curSBC < avg ) {
			System.out.println( "below" );
		} else {
			System.out.println( "above or equal" );
		}
	}

	private void backtrack( char[] letters, int i, int N ) {
		if ( i == N ) {
			totalSBC += sbc( letters );
			++words;
		} else {
			char[] extenders = cons;

			if ( i % 2 == 1 ) {
				extenders = vows;
			}

			for ( char ch : extenders ) {
				int occs = 0;
				for ( int j = 0; j < i; ++j ) {
					if ( letters[j] == ch ) {
						++occs;
					}
				}

				if ( occs < 2 ) {
					letters[i] = ch;
					backtrack( letters, i + 1, N );
				}
			}
		}
	}

	private double sbc( char[] w ) {
		double sbc = 0.0;

		for ( int i = 1; i <= w.length; ++i ) {
			sbc += px[w[i - 1] - 'a'] * i;
		}

		return sbc;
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
