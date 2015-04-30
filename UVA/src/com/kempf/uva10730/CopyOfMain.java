package com.kempf.uva10730;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int n;
		int[] ns = new int[ 10000 ];
		StringBuilder buffer = new StringBuilder( 16000 );

		while ( ( n = reader.nextInt( true ) ) != 0 ) {
			for ( int i = 0; i < n; ++i ) {
				ns[i] = reader.nextInt( false );
			}

			boolean anti = true;
			for ( int i = 0; i < n && anti; ++i ) {
				for ( int j = i + 1; j < n && anti; ++j ) {
					for ( int k = j + 1; k < n; ++k ) {
						if ( ns[k] - ns[j] == ns[j] - ns[i] ) {
							anti = false;
							break;
						}
					}
				}
			}

			buffer.append( anti ? "yes" : "no" ).append( '\n' );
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

		public int nextInt( boolean colon ) {
			String next = next();

			if ( colon && next.endsWith( ":" ) ) {
				next = next.substring( 0, next.length() - 1 );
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
