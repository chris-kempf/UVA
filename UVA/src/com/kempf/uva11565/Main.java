package com.kempf.uva11565;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	static void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < cases; ++i ) {
			int A = reader.nextInt();
			int B = reader.nextInt();
			int C = reader.nextInt();
			int limit = (int) Math.sqrt( C );

			boolean foundSolution = false;
			for ( int x = -limit; x <= limit && !foundSolution; ++x ) {
				int lowY = -limit;

				if ( x != 0 ) {
					lowY = B / x;

					if ( lowY > 0 ) {
						lowY = -lowY;
					}
				}

				for ( int y = lowY; y <= limit && x + y <= A && !foundSolution; ++y ) {
					if ( x == y ) {
						continue;
					}

					int z = A - x - y;

					if ( y == z || x == z ) {
						continue;
					}

					if ( x + y + z == A && x * y * z == B && x * x + y * y + z * z == C ) {
						foundSolution = true;
						buffer.append( String.format( "%d %d %d", x, y, z ) ).append( '\n' );
					}
				}

			}

			if ( !foundSolution ) {
				buffer.append( "No solution." ).append( '\n' );
			}
		}

		System.out.print( buffer );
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
		try {
			solve();
		} catch ( IOException e ) {
			e.printStackTrace();
		}
	}

}
