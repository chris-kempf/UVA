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
				buffer.append( 0 ).append( ' ' ).append( 0 ).append( ' ' ).append( S ).append( ' ' ).append( 0 ).append( '\n' );
			} else if ( y1 == y2 ) {
				buffer.append( 0 ).append( ' ' ).append( 0 ).append( ' ' ).append( 0 ).append( ' ' ).append( S ).append( '\n' );
			} else {
				int nx1 = y1;
				int ny1 = -x1;
				int nx2 = y2;
				int ny2 = -x2;
				int yscale = Math.min( Math.min( nx1, ny1 ), Math.min( nx2, ny2 ) );

				if ( yscale < 0 ) {
					yscale = -yscale;
					nx2 += yscale;
					ny2 += yscale;
					nx1 += yscale;
					ny1 += yscale;
				}

				int xscale = S - Math.max( nx1, nx2 );
				if ( xscale < 0 ) {
					nx1 += xscale;
					nx2 += xscale;
				}

				buffer.append( nx1 ).append( ' ' ).append( ny1 ).append( ' ' ).append( nx2 ).append( ' ' ).append( ny2 ).append( '\n' );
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
