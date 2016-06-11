package com.kempf.uva11207;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			double max = 0.0;
			int idx = 0;

			for ( int n = 0; n < N; ++n ) {
				int smallSide = reader.nextInt();
				int bigSide = reader.nextInt();

				if ( smallSide > bigSide ) {
					int t = smallSide;
					smallSide = bigSide;
					bigSide = t;
				}

				double cur = usable( smallSide, bigSide );
				if ( cur > max ) {
					max = cur;
					idx = n + 1;
				}
			}

			buffer.append( idx ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private double usable( double small, double big ) {
		double a = 0.0;
		if ( big / small > 4.0 || Math.abs( ( big / small ) - 4.0 ) < 1e-8 ) {
			a = small * small * 4.0;
		}

		double b = 0.0;
		double side = small / 2.0;
		b = side * side * 4;

		return Math.max( a, b );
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
