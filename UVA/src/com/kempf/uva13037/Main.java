package com.kempf.uva13037;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 1; t <= T; ++t ) {
			buffer.append( "Case #" ).append( t ).append( ":\n" );
			
			int L = reader.nextInt();
			int R = reader.nextInt();
			int S = reader.nextInt();

			int[] Ls = load( L );
			int[] Rs = load( R );
			int[] Ss = load( S );

			find( Ls, Rs, Ss );
			find( Rs, Ls, Ss );
			find( Ss, Rs, Ls );
		}

		System.out.print( buffer );
	}

	private void find( int[] a, int[] b, int[] c ) {
		int un = 0;
		int others = 0;

		for ( int i = 0; i < a.length; ++i ) {
			if ( a[i] > 0 && b[i] == 0 && c[i] == 0 ) {
				++un;
			}

			if ( a[i] == 0 && b[i] > 0 && c[i] > 0 ) {
				++others;
			}
		}

		buffer.append( un ).append( ' ' ).append( others ).append( '\n' );
	}

	private int[] load( int num ) {
		int[] cts = new int[ 100000 ];

		for ( int i = 0; i < num; ++i ) {
			++cts[reader.nextInt()];
		}
		return cts;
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
