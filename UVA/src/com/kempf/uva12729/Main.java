package com.kempf.uva12729;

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

		for ( int i = 1; i <= cases; ++i ) {
			int r = reader.nextInt();
			int c = reader.nextInt();

			if ( r < c ) {
				int temp = r;
				r = c;
				c = temp;
			}

			int cr = 0;
			int cc = 0;
			int a = 0;
			int b = r * c;

			while ( cc < c ) {
				if ( cr + 2 > r ) {
					cr = 0;
					cc += 2;

					if ( r % 2 == 1 ) {
						cr = 2;
					}
				}

				if ( cr + 2 <= r && cc + 2 <= c ) {
					a += 4;
					b -= 4;
				}

				cr += 4;
				if ( cr == r ) {
					cr = 2;
					cc += 2;
				}
			}

			buffer.append( "Case #" ).append( i ).append( ": " ).append( calc( a, b ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private Winner calc( int a, int b ) {
		if ( a > b ) {
			return Winner.Ana;
		} else if ( b > a ) {
			return Winner.Bob;
		} else {
			return Winner.Draw;
		}
	}

	private static enum Winner {
		Ana, Bob, Draw;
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
