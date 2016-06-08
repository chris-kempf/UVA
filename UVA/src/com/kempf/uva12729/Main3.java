package com.kempf.uva12729;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main3 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int r = reader.nextInt();
			int c = reader.nextInt();

			if ( r < c ) {
				int temp = r;
				r = c;
				c = temp;
			}

			Owner[][] g = new Owner[ r ][ c ];
			int cr = 0;
			int cc = 0;
			Owner turn = Owner.Ana;

			while ( cr < r && cc < c ) {
				if ( cr + 2 >= r ) {
					cr = 0;
					cc += 2;
				}

				if ( turn == Owner.Ana ) {
					if ( cr + 2 <= r && cc + 2 <= c ) {
						for ( int row = cr; row < cr + 2; ++row ) {
							for ( int col = cc; col < cc + 2; ++col ) {
								g[row][col] = Owner.Ana;
							}
						}
					}
					cr += 2;
				} else {
					if ( cc + 2 < c ) {
						g[cr + 2][cc + 2] = Owner.Bob;
					} else {
						cc += 2;
					}
				}
			}

			buffer.append( "Case #" ).append( i ).append( ": " ).append( calc( g, r, c ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private Winner calc( Owner[][] g, int r, int c ) {
		int a = 0;
		int b = 0;

		for ( int row = 0; row < r; ++row ) {
			for ( int col = 0; col < c; ++col ) {
				if ( g[row][col] == null || g[row][col] == Owner.Bob ) {
					++b;
				} else {
					++a;
				}
			}
		}

		if ( a > b ) {
			return Winner.Ana;
		} else if ( b > a ) {
			return Winner.Bob;
		} else {
			return Winner.Draw;
		}
	}

	private static enum Winner {
		Ana, Bob, Draw;
	}

	private static enum Owner {
		Ana {
			@Override
			public Owner next() {
				return Bob;
			}
		},
		Bob {
			@Override
			public Owner next() {
				return Ana;
			}
		};

		public abstract Owner next();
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
		new Main3().solve();
	}

}
