package com.kempf.uva11342;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int LIMIT = 224;
	static int[] sqs;
	static int[][] res = new int[ 50001 ][ 4 ];

	static {
		sqs = new int[ LIMIT ];

		for ( int i = 0; i < sqs.length; ++i ) {
			sqs[i] = i * i;
		}

		for ( int a = 0; a < sqs.length; ++a ) {
			for ( int b = 0; b < sqs.length; ++b ) {
				if ( sqs[a] + sqs[b] > 50000 ) {
					break;
				}

				for ( int c = 0; c < sqs.length; ++c ) {
					int total = sqs[a] + sqs[b] + sqs[c];

					if ( total <= 50000 && res[total][0] == 0 ) {
						res[total][0] = 1;
						res[total][1] = a;
						res[total][2] = b;
						res[total][3] = c;
					}
				}
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 32000 );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();

			if ( res[N][0] == 1 ) {
				buffer.append( res[N][1] ).append( ' ' ).append( res[N][2] ).append( ' ' ).append( res[N][3] ).append( '\n' );
			} else {
				buffer.append( -1 ).append( '\n' );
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
