package com.kempf.uva13132;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private static List<Integer> ps;
	private static boolean[] sieve;

	static {
		ps = new ArrayList<Integer>();
		sieve = new boolean[ 100001 ];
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
		if ( N == 1 ) {
			return 1;
		}

		if ( sieve[N] ) {
			return N - 1;
		}

		double mult = 1.0;

		for ( int p : ps ) {
			if ( p <= N ) {
				if ( N % p == 0 ) {
					mult *= ( 1.0 - ( 1.0 / p ) );
				}
			} else {
				break;
			}
		}

		return (int) Math.round( mult * N );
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
		new Main2().solve();
	}

}
