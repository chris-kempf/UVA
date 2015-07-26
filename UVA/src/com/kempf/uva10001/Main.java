package com.kempf.uva10001;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private boolean eden = false;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int stateId;

		while ( ( stateId = reader.nextInt() ) != -1 ) {
			int N = reader.nextInt();
			String target = reader.next();
			char[] state = new char[ target.length() ];
			eden = true;

			if ( stateId == 0 ) {
				if ( stateToLong( target.toCharArray() ) != 0 ) {
					System.out.println( "GARDEN OF EDEN" );
				} else {
					System.out.println( "REACHABLE" );
				}
			} else {
				backtrack( state, target.toCharArray(), new StateManager( stateId ), N, 0, stateToLong( target.toCharArray() ) );
				System.out.println( eden ? "GARDEN OF EDEN" : "REACHABLE" );
			}
		}
	}

	private void backtrack( char[] state, char[] targ, StateManager manager, int N, int idx, long ts ) {
		if ( !eden ) {
			return;
		} else if ( idx == N ) {
			if ( stateToLong( manager.nextState( state ) ) == ts ) {
				eden = false;
			}
		} else {
			int checkpoint = idx - 2;

			if ( checkpoint < 1 ) {
				state[idx] = '1';
				backtrack( state, targ, manager, N, idx + 1, ts );
				state[idx] = '0';
				backtrack( state, targ, manager, N, idx + 1, ts );
			} else if ( manager.next( state, checkpoint ) == targ[checkpoint] ) {
				state[idx] = '1';
				backtrack( state, targ, manager, N, idx + 1, ts );
				state[idx] = '0';
				backtrack( state, targ, manager, N, idx + 1, ts );
			}
		}
	}

	private long stateToLong( char[] ss ) {
		long val = 0;
		long pow = 1;

		for ( int i = ss.length - 1; i >= 0; --i ) {
			if ( ss[i] == '1' ) {
				val += pow;
			}

			pow <<= 1;
		}

		return val;
	}

	private static class StateManager {
		private byte[] states = new byte[ 8 ];

		public StateManager( int id ) {
			int idx = 0;

			while ( id > 0 ) {
				if ( id % 2 == 1 ) {
					states[idx] = 1;
				}

				id /= 2;
				++idx;
			}
		}

		public char[] nextState( char[] ss ) {
			char[] next = new char[ ss.length ];

			for ( int i = 0; i < ss.length; ++i ) {
				next[i] = next( ss, i );
			}

			return next;
		}

		public char next( char[] ss, int idx ) {
			int lidx = idx == 0 ? ss.length - 1 : idx - 1;
			int ridx = idx == ss.length - 1 ? 0 : idx + 1;

			return (char) ( states[stateLookup( ss[lidx] - '0', ss[idx] - '0', ss[ridx] - '0' )] + '0' );
		}

		private int stateLookup( int left, int middle, int right ) {
			return left * 4 + middle * 2 + right * 1;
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
