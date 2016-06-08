package com.kempf.uva12793;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			int np = reader.nextInt();

			if ( np == -1 ) {
				break;
			}

			int planets = reader.nextInt();
			Plane[] planes = new Plane[ np ];
			for ( int j = 0; j < np; ++j ) {
				planes[j] = new Plane( reader.nextInt(), reader.nextInt(), reader.nextInt(), reader.nextInt() );
			}

			int[] cts = new int[ np ];
			int max = 0;
			for ( int p = 0; p < planets; ++p ) {
				int x = reader.nextInt();
				int y = reader.nextInt();
				int z = reader.nextInt();

				for ( int pl = 0; pl < np; ++pl ) {
					if ( planes[pl].contains( x, y, z ) ) {
						++cts[pl];
						if ( cts[pl] > max ) {
							max = cts[pl];
						}
						break;
					}
				}
			}

			buffer.append( max ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Plane {
		private int A;
		private int B;
		private int C;
		private int D;

		public Plane( int a, int b, int c, int d ) {
			A = a;
			B = b;
			C = c;
			D = d;
		}

		public boolean contains( int x, int y, int z ) {
			return x * A + y * B + z * C == D;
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
