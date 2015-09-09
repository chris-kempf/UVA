package com.kempf.uva10880;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Set<Integer> cookiesPerGuest = new HashSet<Integer>();

		for ( int i = 1; i <= cases; ++i ) {
			cookiesPerGuest.clear();
			buffer.append( "Case #" ).append( i ).append( ":" );
			int baked = reader.nextInt();
			int left = reader.nextInt();

			if ( baked == left ) {
				buffer.append( " 0\n" );
				continue;
			}
			int eaten = baked - left;
			int lim = (int) Math.round( Math.sqrt( eaten ) ) + 1;
			for ( int j = 1; j <= lim; ++j ) {
				if ( eaten % j == 0 ) {
					int cg = eaten / j;

					if ( cg > left ) {
						cookiesPerGuest.add( cg );
					}

					if ( j > left ) {
						cookiesPerGuest.add( j );
					}
				}
			}

			List<Integer> ans = new ArrayList<Integer>( cookiesPerGuest );
			Collections.sort( ans );
			for ( int c : ans ) {
				buffer.append( ' ' ).append( c );
			}

			buffer.append( '\n' );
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
