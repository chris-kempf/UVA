package com.kempf.uva11342;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class CopyOfMain {
	private static int LIMIT = 224;
	static int[] sqs;
	static int[][] sqSums;
	static Set<Integer> sqSet;

	static {
		sqs = new int[ LIMIT ];
		sqSums = new int[ LIMIT ][ LIMIT ];
		sqSet = new HashSet<Integer>();

		for ( int i = 0; i < sqs.length; ++i ) {
			sqs[i] = i * i;
			sqSet.add( sqs[i] );
		}

		for ( int i = 0; i < sqs.length; ++i ) {
			for ( int j = 0; j < sqs.length; ++j ) {
				sqSums[i][j] = sqs[i] + sqs[j];
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 32000 );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();

			boolean found = false;
			for ( int a = 0; a < sqs.length && !found && sqs[a] <= N; ++a ) {
				for ( int b = 0; b < sqs.length && sqs[b] <= N; ++b ) {
					int csq = N - sqSums[a][b];

					if ( sqSet.contains( csq ) ) {
						int c = (int) Math.sqrt( csq );
						buffer.append( a ).append( ' ' ).append( b ).append( ' ' ).append( c ).append( '\n' );
						found = true;
						break;
					}
				}
			}

			if ( !found ) {
				buffer.append( -1 ).append( '\n' );
			}
		}

		System.out.println( buffer );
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
