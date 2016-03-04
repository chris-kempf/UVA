package com.kempf.uva516;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final int MAX = 32768;
	private static List<Integer> ps;

	static {
		int[] sieve = new int[ MAX ];

		for ( int inc = 2; inc < MAX; ++inc ) {
			for ( int j = inc + inc; j < MAX; j += inc ) {
				sieve[j] = 1;
			}
		}

		ps = new ArrayList<Integer>();
		for ( int i = 2; i < MAX; ++i ) {
			if ( sieve[i] == 0 ) {
				ps.add( i );
			}
		}

	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String next = reader.readln();

			if ( next.trim().equals( "0" ) ) {
				break;
			}

			String[] pe = next.trim().split( "\\s+" );
			int num = 1;
			for ( int i = 0; i < pe.length; i += 2 ) {
				num *= Math.pow( Integer.parseInt( pe[i] ), Integer.parseInt( pe[i + 1] ) );
			}

			factor( num - 1 );
		}

		System.out.print( buffer );
	}

	private void factor( int num ) {
		boolean first = true;

		for ( int i = ps.size() - 1; i >= 0; --i ) {
			int p = ps.get( i );
			int e = 0;

			while ( num % p == 0 ) {
				++e;
				num /= p;
			}

			if ( e > 0 ) {
				if ( first ) {
					first = false;
				} else {
					buffer.append( ' ' );
				}

				buffer.append( p ).append( ' ' ).append( e );
			}
		}

		buffer.append( '\n' );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
