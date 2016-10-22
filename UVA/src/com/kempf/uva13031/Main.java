package com.kempf.uva13031;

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
		int T = reader.nextInt();

		for ( int t = 1; t <= T; ++t ) {
			int N = reader.nextInt();
			Power[] p = new Power[ N ];
			long units = 0;

			for ( int n = 0; n < N; ++n ) {
				p[n] = new Power( reader.nextInt(), reader.nextInt() );
				units += p[n].num;
			}

			Arrays.sort( p );
			long best = 0;
			for ( int n = 0; n < N; ++n ) {
				long cur = p[n].pow * units;
				if ( cur > best ) {
					best = cur;
				}
				units -= p[n].num;
			}

			buffer.append( "Case " ).append( t ).append( ": " ).append( best ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Power implements Comparable<Power> {
		private int num;
		private int pow;

		public Power( int num, int pow ) {
			this.num = num;
			this.pow = pow;
		}

		@Override
		public int compareTo( Power o ) {
			return pow - o.pow;
		}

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
