package com.kempf.uva11617;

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

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int C = reader.nextInt();
			int R = reader.nextInt();

			int extraRowSteps = 0;
			boolean uninitialized = true;
			List<State> states = new ArrayList<State>();
			State[] next = new State[ C ];

			for ( int r = 0; r < R; ++r ) {
				char[] row = reader.next().toCharArray();

				int left = -1;
				int right = -1;
				for ( int col = 0; col < C; ++col ) {
					if ( ( row[col] - '0' ) % 2 == 0 ) {
						if ( left == -1 ) {
							left = col;
						}

						right = col;
					}
				}

				Arrays.fill( next, null );

				if ( left == -1 ) {
					++extraRowSteps;
				} else if ( uninitialized ) {
					states.add( new State( right, right + extraRowSteps ) );
					uninitialized = false;
					extraRowSteps = 0;
				} else {
					for ( State state : states ) {
						int steps = state.steps + extraRowSteps + 1;
						int c = state.c;

						if ( c >= right && c >= left ) {
							saveState( next, new State( left, steps + c - left ) );

						} else if ( c <= right && c <= left ) {
							saveState( next, new State( right, steps + right - c ) );

						} else {
							saveState( next, new State( right, steps + 2 * Math.abs( c - left ) + Math.abs( c - right ) ) );
							saveState( next, new State( left, steps + 2 * Math.abs( c - right ) + Math.abs( c - left ) ) );
						}
					}
					extraRowSteps = 0;
					states.clear();

					for ( int c = 0; c < C; ++c ) {
						if ( next[c] != null ) {
							states.add( next[c] );
						}
					}
				}
			}

			if ( states.isEmpty() ) {
				buffer.append( "0\n" );
			} else {
				int min = Integer.MAX_VALUE;
				for ( State s : states ) {
					if ( s.steps < min ) {
						min = s.steps;
					}
				}

				buffer.append( min ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void saveState( State[] states, State ns ) {
		if ( states[ns.c] == null || ns.steps < states[ns.c].steps ) {
			states[ns.c] = ns;
		}
	}

	private static class State {
		private int c;
		private int steps;

		public State( int c, int steps ) {
			this.c = c;
			this.steps = steps;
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
