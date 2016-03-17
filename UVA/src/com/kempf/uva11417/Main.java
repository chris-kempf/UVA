package com.kempf.uva11417;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private int[][] GCDs = new int[ 501 ][ 501 ];
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] gcds = precalc();
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			buffer.append( gcds[N] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[] precalc() {
		int[] gcds = new int[ 501 ];

		for ( int N = 2; N < gcds.length; ++N ) {
			int sumGCDs = 0;

			for ( int i = 1; i < N; i++ ) {
				for ( int j = i + 1; j <= N; j++ ) {
					sumGCDs += GCD( i, j );
				}
			}

			gcds[N] = sumGCDs;
		}

		return gcds;
	}

	private int GCD( int a, int b ) {
		if ( b > a ) {
			int temp = a;
			a = b;
			b = temp;
		}
		int A = a;
		int B = b;

		if ( GCDs[a][b] != 0 ) {
			return GCDs[a][b];
		}

		while ( b != 0 ) {
			int temp = b;
			b = a % b;
			a = temp;
		}

		return GCDs[A][B] = a;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
