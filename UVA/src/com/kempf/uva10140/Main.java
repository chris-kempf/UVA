package com.kempf.uva10140;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private List<Long> ps = new ArrayList<Long>();
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			long L = reader.nextInt();

			if ( L == -1 ) {
				break;
			}

			long U = reader.nextInt();
			ps( L, U );
		}

		System.out.print( buffer );
	}

	private void ps( long L, long U ) {
		ps.clear();

		long start = L % 2 == 0 ? L + 1 : L;
		if ( L == 2 ) {
			start = 2;
		}

		for ( long i = start; i <= U; i += 2 ) {
			if ( isPrime( i ) ) {
				ps.add( i );
			}

			if ( i == 2 ) {
				--i;
			}
		}

		long smDist = Integer.MAX_VALUE;
		long laDist = 0;
		long sm1 = 0;
		long sm2 = 0;
		long la1 = 0;
		long la2 = 0;

		for ( int i = 1, lim = ps.size(); i < lim; ++i ) {
			long p1 = ps.get( i - 1 );
			long p2 = ps.get( i );

			if ( p2 - p1 < smDist ) {
				smDist = p2 - p1;
				sm1 = p1;
				sm2 = p2;
			}

			if ( p2 - p1 > laDist ) {
				laDist = p2 - p1;
				la1 = p1;
				la2 = p2;
			}
		}

		if ( laDist == 0 ) {
			buffer.append( "There are no adjacent primes.\n" );
		} else {
			buffer.append( sm1 ).append( ',' ).append( sm2 ).append( " are closest, " ).append( la1 ).append( ',' ).append( la2 )
					.append( " are most distant.\n" );
		}
	}

	private boolean isPrime( long N ) {
		if ( N == 2 ) {
			return true;
		}

		long max = (int) Math.ceil( Math.sqrt( N ) );
		for ( long i = 2; i <= max; ++i ) {
			if ( N % i == 0 ) {
				return false;
			}
		}

		return true;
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
