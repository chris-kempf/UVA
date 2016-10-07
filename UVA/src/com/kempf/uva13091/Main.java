package com.kempf.uva13091;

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
			buffer.append( "Case " ).append( i ).append( ": " );
			boolean noBall = false;
			int barIdx = -1;

			for ( int j = 0; j < 5; ++j ) {
				char[] line = reader.next().toCharArray();
				if ( barIdx == -1 ) {
					for ( int k = 0; k < 5; ++k ) {
						if ( line[k] == '|' ) {
							barIdx = k;
							break;
						}
					}
				}

				for ( int k = 0; k < 5; ++k ) {
					if ( line[k] == '<' && k < barIdx || line[k] == '>' && k > barIdx ) {
						noBall = true;
					}
				}
			}

			buffer.append( noBall ? "No Ball" : "Thik Ball" ).append( '\n' );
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
