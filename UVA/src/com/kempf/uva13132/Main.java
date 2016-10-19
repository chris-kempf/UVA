package com.kempf.uva13132;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private static List<Integer> ps;
	private static boolean[] sieve;
	private static int[] totients;

	static {
		ps = new ArrayList<Integer>();
		sieve = new boolean[ 100001 ];
		totients = new int[ 100001 ];
		Arrays.fill( sieve, true );
		int lim = (int) Math.ceil( Math.sqrt( 100001 ) );

		for ( int p = 2; p <= lim; ++p ) {
			for ( int mark = p + p; mark < 100001; mark += p ) {
				sieve[mark] = false;
			}
		}

		for ( int p = 2; p < sieve.length; ++p ) {
			if ( sieve[p] ) {
				ps.add( p );
			}
		}

		totients[1] = 1;
		for ( int i = 0, pct = ps.size(); i < pct; ++i ) {
			int p1 = ps.get( i );
			totients[p1] = p1 - 1;

			for ( int j = i + 1; j < pct; ++j ) {
				int p2 = ps.get( j );
				long sp = (long) p1 * (long) p2;

				if ( sp < totients.length ) {
					totients[(int) sp] = totients[p1] * ( p2 - 1 );
				}
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			buffer.append( totient( N ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int totient( int N ) {
		if ( totients[N] > 0 ) {
			return totients[N];
		}

		double mult = 1.0;
		int orig = N;
		for ( int p : ps ) {
			if ( p <= N ) {
				if ( N % p == 0 ) {
					mult *= ( 1.0 - ( 1.0 / p ) );
					N /= p;
				}
			} else {
				break;
			}
		}

		return (int) Math.round( mult * orig );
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
