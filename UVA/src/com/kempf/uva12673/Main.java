package com.kempf.uva12673;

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
		int G;

		while ( ( G = reader.nextInt() ) != -1 ) {
			int buy = reader.nextInt();
			Game[] gs = new Game[ G ];

			for ( int g = 0; g < G; ++g ) {
				gs[g] = new Game( reader.nextInt(), reader.nextInt() );
			}

			Arrays.sort( gs );
			int pts = 0;

			for ( Game g : gs ) {
				if ( g.dif > 0 ) {
					pts += 3;
				} else if ( g.dif == 0 ) {
					if ( buy > 0 ) {
						--buy;
						pts += 3;
					} else {
						++pts;
					}
				} else if ( buy >= -g.dif ) {
					if ( buy > -g.dif ) {
						pts += 3;
						buy -= Math.abs( g.dif );
						--buy;
					} else {
						++pts;
						buy -= Math.abs( g.dif );
					}
				}
			}

			buffer.append( pts ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Game implements Comparable<Game> {
		private int dif;

		public Game( int gf, int ga ) {
			dif = gf - ga;
		}

		@Override
		public int compareTo( Game o ) {
			return o.dif - dif;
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
