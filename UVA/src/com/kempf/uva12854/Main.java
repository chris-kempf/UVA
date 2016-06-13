package com.kempf.uva12854;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int first = reader.nextInt();

			if ( first == -1 ) {
				break;
			}

			int[] ca = new int[ 5 ];
			int[] cb = new int[ 5 ];
			ca[0] = first;
			for ( int i = 1; i < 10; ++i ) {
				if ( i < 5 ) {
					ca[i] = reader.nextInt();
				} else {
					cb[i - 5] = reader.nextInt();
				}
			}

			boolean comp = true;
			for ( int i = 0; i < 5; ++i ) {
				if ( ( ca[i] ^ cb[i] ) != 1 ) {
					comp = false;
				}
			}

			buffer.append( comp ? 'Y' : 'N' ).append( '\n' );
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
