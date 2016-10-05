package com.kempf.uva13131;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();
			int K = reader.nextInt();

			buffer.append( divs( N, K ) ).append( '\n' );
		}

		System.out.print( buffer );

	}

	private int divs( int num, int K ) {
		int sum = 0;
		Set<Integer> fs = new HashSet<Integer>();
		int lim = (int) Math.ceil( Math.sqrt( num ) );

		for ( int i = 1; i <= lim; ++i ) {
			if ( num % i == 0 ) {
				if ( !fs.contains( i ) && i % K != 0 ) {
					sum += i;
					fs.add( i );
				}

				int other = num / i;
				if ( !fs.contains( other ) && other % K != 0 ) {
					sum += other;
					fs.add( other );
				}
			}
		}

		return sum;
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
