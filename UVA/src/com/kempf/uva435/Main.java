package com.kempf.uva435;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static int[] masks;
	private static int[] totalStates;

	static {
		totalStates = new int[ 20 ];
		masks = new int[ 20 ];
		int mask = 1;
		int state = 2;

		for ( int i = 0; i < masks.length; ++i ) {
			masks[i] = mask;
			totalStates[i] = state;
			mask <<= 1;
			state <<= 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 32000 );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			int P = reader.nextInt();
			int[] ps = new int[ P ];

			for ( int j = 0; j < P; ++j ) {
				ps[j] = reader.nextInt();
			}

			process( ps, P, buffer );
		}

		System.out.println( buffer );
	}

	private void process( int[] ps, int P, StringBuilder buffer ) {
		int winningCoalition = winningCutoff( ps );
		int[] power = new int[ P ];

		int states = (int) Math.pow( 2, P );
		List<Integer> members = new ArrayList<Integer>( P );

		for ( int state = 1; state < states; ++state ) {
			members.clear();
			int stateVotes = 0;

			for ( int j = 0; j < P; ++j ) {
				if ( ( state & masks[j] ) == masks[j] ) {
					stateVotes += ps[j];
					members.add( j );
				}
			}

			if ( stateVotes >= winningCoalition ) {
				for ( int p : members ) {
					if ( stateVotes - ps[p] < winningCoalition ) {
						++power[p];
					}
				}
			}
		}

		printPower( power, buffer );
	}

	private void printPower( int[] power, StringBuilder buffer ) {
		for ( int i = 0; i < power.length; ++i ) {
			buffer.append( "party " ).append( i + 1 ).append( " has power index " ).append( power[i] ).append( '\n' );
		}
	}

	private int winningCutoff( int[] ps ) {
		int total = 0;

		for ( int p : ps ) {
			total += p;
		}

		return total / 2 + total % 2;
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
