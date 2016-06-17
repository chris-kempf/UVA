package com.kempf.uva11371;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		long N;

		while ( ( N = reader.nextLong() ) != -1 ) {
			char[] ns = String.valueOf( N ).toCharArray();
			Arrays.sort( ns );
			char[] nc = new char[ ns.length ];
			System.arraycopy( ns, 0, nc, 0, nc.length );

			int idx = 0;
			while ( idx < nc.length && nc[idx] == '0' ) {
				++idx;
			}
			if ( idx > 0 ) {
				nc[0] = nc[idx];
				nc[idx] = '0';
			}

			long lohi = Long.parseLong( new String( nc ) );
			char[] reved = new char[ ns.length ];
			int eidx = ns.length - 1;
			for ( int i = 0; i < ns.length; ++i ) {
				reved[i] = ns[eidx--];
			}

			long hilo = Long.parseLong( new String( reved ) );

			buffer.append( hilo ).append( " - " ).append( lohi );
			long d = Math.abs( hilo - lohi );
			buffer.append( " = " ).append( d ).append( " = " ).append( "9 * " ).append( d / 9 ).append( '\n' );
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
