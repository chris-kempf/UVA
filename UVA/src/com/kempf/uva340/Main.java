package com.kempf.uva340;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int[] ns = new int[ 1000 ];
		int[] gs = new int[ 1000 ];
		int gameId = 1;

		while ( ( N = reader.nextInt() ) != 0 ) {
			System.out.println( String.format( "Game %d:", gameId ) );
			for ( int i = 0; i < N; ++i ) {
				ns[i] = reader.nextInt();
			}

			while ( true ) {
				int zs = 0;

				for ( int i = 0; i < N; ++i ) {
					gs[i] = reader.nextInt();

					if ( gs[i] == 0 ) {
						++zs;
					}
				}

				if ( zs == N ) {
					break;
				} else {
					calcGuesses( ns, gs, N );
				}
			}

			++gameId;
		}
	}

	private void calcGuesses( int[] ns, int[] gs, int N ) {
		Set<Integer> is = new HashSet<Integer>();
		int strong = strongMatches( ns, gs, N, is );
		int weak = weakMatches( ns, gs, N, is );

		System.out.println( String.format( "    (%d,%d)", strong, weak ) );
	}

	private int weakMatches( int[] ns, int[] gs, int N, Set<Integer> is ) {
		Set<Integer> js = new HashSet<Integer>( is );
		int ws = 0;

		for ( int i = 0; i < N; ++i ) {
			if ( is.contains( i ) ) {
				continue;
			}

			for ( int j = 0; j < N; ++j ) {
				if ( js.contains( j ) ) {
					continue;
				}

				if ( ns[i] == gs[j] ) {
					++ws;
					is.add( i );
					js.add( j );
					break;
				}
			}
		}

		return ws;
	}

	private int strongMatches( int[] ns, int[] gs, int N, Set<Integer> is ) {
		int ms = 0;

		for ( int i = 0; i < N; ++i ) {
			if ( ns[i] == gs[i] ) {
				++ms;
				is.add( i );
			}
		}

		return ms;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
