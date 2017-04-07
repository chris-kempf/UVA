package com.kempf.uva1644;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final int MAX_P = 1299709;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] primes = primes();
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			int idx = Arrays.binarySearch( primes, N );

			if ( idx >= 0 ) {
				buffer.append( 0 ).append( '\n' );
			} else {
				int adjidx = -( idx + 1 );

				buffer.append( primes[adjidx] - primes[adjidx - 1] ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int[] primes() {
		byte[] ps = new byte[ MAX_P + 1 ];
		for ( int i = 4; i < ps.length; i += 2 ) {
			ps[i] = 1;
		}

		int max = (int) Math.ceil( Math.sqrt( MAX_P ) );
		for ( int j = 3; j <= max; j += 2 ) {
			if ( ps[j] == 0 ) {
				for ( int k = j + j; k < ps.length; k += j ) {
					ps[k] = 1;
				}
			}
		}

		List<Integer> primes = new ArrayList<Integer>();
		for ( int i = 2; i < ps.length; ++i ) {
			if ( ps[i] == 0 ) {
				primes.add( i );
			}
		}

		int[] par = new int[ primes.size() ];
		for ( int i = 0; i < par.length; ++i ) {
			par[i] = primes.get( i );
		}

		return par;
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
