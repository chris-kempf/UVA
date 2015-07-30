package com.kempf.uva12032;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		int[] rungs = new int[ 100000 ];
		StringBuilder buffer = new StringBuilder( 4096 );

		for ( int i = 1; i <= T; ++i ) {
			int nr = reader.nextInt();

			for ( int j = 0; j < nr; ++j ) {
				rungs[j] = reader.nextInt();
			}

			buffer.append( "Case " ).append( i ).append( ": " ).append( jumpMonkey( rungs, nr ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int jumpMonkey( int[] rungs, int nr ) {
		int left = 0;
		int right = rungs[nr - 1];

		while ( left <= right ) {
			int mid = ( left + right ) / 2;
			if ( makesIt( rungs, nr, mid ) ) {
				right = mid - 1;
			} else {
				left = mid + 1;
			}
		}

		return left;
	}

	private boolean makesIt( int[] rungs, int nr, int k ) {
		int last = 0;

		for ( int i = 0; i < nr; ++i ) {
			if ( rungs[i] - last > k ) {
				return false;
			} else if ( rungs[i] - last == k ) {
				--k;
			}

			last = rungs[i];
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
