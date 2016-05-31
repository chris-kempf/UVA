package com.kempf.uva12714;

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
			int x1 = reader.nextInt();
			int y1 = reader.nextInt();
			int x2 = reader.nextInt();
			int y2 = reader.nextInt();

			int S = Math.max( Math.max( x1, y1 ), Math.max( x2, y2 ) );
            
			if ( x1 == x2 ) {
				buffer.append( x1 ).append( ' ' ).append( y1 ).append( ' ' ).append( x1 + 1 ).append( ' ' ).append( y2 ).append( '\n' );
			} else if ( y1 == y2 ) {
				buffer.append( x1 ).append( ' ' ).append( y1 ).append( ' ' ).append( x1 ).append( ' ' ).append( y2 + 1 ).append( '\n' );
			} else {
				int nx = y2;
				int ny = -x2;

				int min = Math.min( nx, ny );
				if ( min < 0 ) {
					min = -min;
					nx += min;
					ny += min;
					x1 += min;
					y1 += min;
				}
				buffer.append( x1 ).append( ' ' ).append( y1 ).append( ' ' ).append( nx ).append( ' ' ).append( ny ).append( '\n' );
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
