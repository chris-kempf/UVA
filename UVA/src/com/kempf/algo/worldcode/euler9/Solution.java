package com.kempf.algo.worldcode.euler9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		int[] ts = triples( 3001 );

		for ( int t = 0; t < T; ++t ) {
			buffer.append( ts[reader.nextInt()] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[] triples( int N ) {
		int[] ts = new int[ N ];
		Arrays.fill( ts, -1 );
		int N2 = N / 2;

		for ( int a = 3; a <= N2; ++a ) {
			for ( int b = a + 1; b <= N2; ++b ) {
				int a2b2 = a * a + b * b;
				int c = (int) Math.ceil( Math.sqrt( a2b2 ) );

				if ( c * c == a2b2 && a + b + c < N ) {
					ts[a + b + c] = a * b * c;
				}
			}
		}

		return ts;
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
