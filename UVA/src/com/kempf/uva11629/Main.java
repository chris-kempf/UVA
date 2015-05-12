package com.kempf.uva11629;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer tokes = new StringTokenizer( Main.readln() );
		int p = Integer.parseInt( tokes.nextToken() );
		int g = Integer.parseInt( tokes.nextToken() );
		Map<String, VotePerc> partyToVotes = new HashMap<String, VotePerc>();

		for ( int i = 0; i < p; ++i ) {
			String[] partyRecord = Main.readln().split( " " );
			partyToVotes.put( partyRecord[0], new VotePerc( partyRecord[1] ) );
		}

		StringBuilder buffer = new StringBuilder( 65556 );
		for ( int i = 1; i <= g; ++i ) {
			int total = 0;
			tokes = new StringTokenizer( Main.readln() );
			int len = tokes.countTokens();

			for ( int j = 0; j < len - 2; ++j ) {
				String next = tokes.nextToken();

				if ( j % 2 == 1 ) {
					continue;
				}

				total += partyToVotes.get( next ).getVal();
			}

			Op op = Op.loadOp( tokes.nextToken() );
			int comp = Integer.parseInt( tokes.nextToken() ) * 10;

			if ( op.comp( total, comp ) ) {
				buffer.append( "Guess #" ).append( i ).append( " was correct." ).append( '\n' );
			} else {
				buffer.append( "Guess #" ).append( i ).append( " was incorrect." ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static enum Op {
		LessThan() {
			public boolean comp( int a, int b ) {
				return a < b;
			}
		},
		GreaterThan() {
			public boolean comp( int a, int b ) {
				return a > b;
			}
		},
		LessEqual() {
			public boolean comp( int a, int b ) {
				return a <= b;
			}
		},
		GreaterEqual() {
			public boolean comp( int a, int b ) {
				return a >= b;
			}
		},
		Equal() {
			public boolean comp( int a, int b ) {
				return a == b;
			}
		};

		public static boolean isOp( String op ) {
			return op.equals( ">" ) || op.equals( "<" ) || op.equals( ">=" ) || op.equals( "<=" ) || op.equals( "=" );
		}

		public static Op loadOp( String op ) {
			if ( ">".equals( op ) ) {
				return GreaterThan;
			} else if ( "<".equals( op ) ) {
				return LessThan;
			} else if ( "<=".equals( op ) ) {
				return LessEqual;
			} else if ( ">=".equals( op ) ) {
				return GreaterEqual;
			} else {
				return Equal;
			}
		}

		public abstract boolean comp( int a, int b );

	}

	private static class VotePerc {
		private int val;

		public VotePerc( String num ) {
			String[] chunks = num.split( "\\." );
			val = Integer.parseInt( chunks[0] ) * 10 + Integer.parseInt( chunks[1] );
		}

		public int getVal() {
			return val;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
