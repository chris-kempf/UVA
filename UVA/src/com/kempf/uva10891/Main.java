package com.kempf.uva10891;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private long[] pips;
	private int N;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( ( N = reader.nextInt() ) != 0 ) {
			pips = new long[ N ];

			for ( int i = 0; i < N; ++i ) {
				pips[i] = reader.nextInt();
			}

			play();
		}

		System.out.print( buffer );
	}

	private void play() {
		long maxDif = Long.MIN_VALUE;

		for ( int cut = 0; cut < pips.length; ++cut ) {
			int left = 0;
			int right = 0;
			for ( int i = 0; i < N; ++i ) {
				if ( i < cut ) {
					right += pips[i];
				} else {
					left += pips[i];
				}
			}

			if ( left > 0 && right <= 0 && left > maxDif ) {
				maxDif = left;
			} else if ( left - right > maxDif ) {
				maxDif = left - right;
			}

			if ( right > 0 && left <= 0 && right > maxDif ) {
				maxDif = right;
			} else if ( right - left > maxDif ) {
				maxDif = right - left;
			}
		}

		buffer.append( maxDif ).append( '\n' );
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
		new Main().solve();
	}

}
