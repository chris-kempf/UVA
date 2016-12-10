package com.kempf.uva12650;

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
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			Set<Integer> s = s( N );
			int R = reader.nextInt();

			for ( int r = 0; r < R; ++r ) {
				s.remove( reader.nextInt() );
			}

			List<Integer> miss = new ArrayList<Integer>( s );
			Collections.sort( miss );

			if ( miss.isEmpty() ) {
				buffer.append( "*\n" );
			} else {
				for ( int m = 0, lim = miss.size(); m < lim; ++m ) {
					buffer.append( miss.get( m ) ).append( ' ' );
				}

				buffer.append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private Set<Integer> s( int N ) {
		Set<Integer> s = new HashSet<Integer>();

		for ( int i = 1; i <= N; ++i ) {
			s.add( i );
		}

		return s;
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
