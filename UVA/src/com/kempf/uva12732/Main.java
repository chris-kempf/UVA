package com.kempf.uva12732;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int coins = reader.nextInt();

			int left = 1;
			int right = coins;

			while ( left != right ) {
				int range = right - left + 1;
				int perSide = range / 3;
				if ( perSide == 0 ) {
					perSide = 1;
				}

				buffer.setLength( 0 );
				buffer.append( "Test" );
				for ( int j = 0; j < perSide; ++j ) {
					buffer.append( ' ' ).append( left + j );
				}

				for ( int j = perSide - 1; j >= 0; --j ) {
					buffer.append( ' ' ).append( right - j );
				}

				System.out.println( buffer );
				System.out.flush();
				int res = reader.nextInt();

				if ( res == 0 ) {
					left += perSide;
					right -= perSide;
				} else if ( res == -1 ) {
					left = right - perSide + 1;
				} else {
					right = left + perSide - 1;
				}
			}

			System.out.println( "Answer " + left );
			System.out.flush();
		}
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
