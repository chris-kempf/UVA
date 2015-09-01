package com.kempf.uva12531;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Set<Integer> as = angles();
		int a;

		while ( ( a = reader.nextInt() ) != -1 ) {
			if ( as.contains( a ) ) {
				System.out.println( 'Y' );
			} else {
				System.out.println( 'N' );
			}
		}
	}

	private Set<Integer> angles() {
		Set<Integer> angles = new HashSet<Integer>();
		angles.add( 0 );

		int hour = 0;
		for ( int min = 0; min < 720; ++min ) {
			if ( min % 12 == 0 ) {
				++hour;
			}

			int minsInHour = min % 60;
			int hdeg = hour * 6;
			int mdeg = minsInHour * 6;

			if ( mdeg > hdeg ) {
				int d = mdeg - hdeg;

				if ( d > 180 ) {
					angles.add( 360 - d );
				} else {
					angles.add( d );
				}
			} else {
				int d = hdeg - mdeg;

				if ( d > 180 ) {
					angles.add( 360 - d );
				} else {
					angles.add( d );
				}
			}
		}

		return angles;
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
