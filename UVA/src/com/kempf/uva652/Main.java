package com.kempf.uva652;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Set<NinePuzzle> seen = new HashSet<NinePuzzle>();
	private Set<NinePuzzle> unsolvable = new HashSet<NinePuzzle>();
	private String solution;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			if ( i > 1 ) {
				buffer.append( '\n' );
			}

			char[] p = new char[ 9 ];
			for ( int j = 0; j < 9; ++j ) {
				p[j] = reader.next().charAt( 0 );
			}

			NinePuzzle nines = new NinePuzzle( p );
			if ( nines.winner() ) {
				buffer.append( '\n' );
			} else {
				search( nines );
			}
		}

		System.out.print( buffer );
	}

	private void search( NinePuzzle nines ) {
		if ( unsolvable.contains( nines ) ) {
			buffer.append( "unsolvable" );
		} else {
			seen.clear();
			solution = null;

			astar( nines );

			if ( solution == null ) {
				unsolvable.addAll( seen );
				buffer.append( "unsolvable" );
			} else {
				buffer.append( solution );
			}
		}

		buffer.append( '\n' );
	}

	private void astar( NinePuzzle nines ) {
		PriorityQueue<NinePuzzle> q = new PriorityQueue<NinePuzzle>();
		q.add( nines );

		while ( !q.isEmpty() ) {
			NinePuzzle next = q.remove();
			seen.add( next );

			if ( next.winner() ) {
				solution = next.buffer.toString();
				return;
			} else {
				for ( NinePuzzle p : next.move() ) {
					if ( !seen.contains( p ) ) {
						q.add( p );
					}
				}
			}
		}
	}

	private static class NinePuzzle implements Comparable<NinePuzzle> {
		private static final char[] WINNER = "12345678x".toCharArray();

		private char[] state;
		private int x;
		private StringBuilder buffer = new StringBuilder( 32 );
		private int hammingDist;

		public NinePuzzle( char[] state ) {
			this.state = state;

			for ( int i = 0; i < state.length; ++i ) {
				if ( state[i] != WINNER[i] ) {
					++hammingDist;
				}

				if ( state[i] == 'x' ) {
					x = i;
				}
			}
		}

		public NinePuzzle( char[] state, int x, String moves, char lastMove ) {
			this.state = state;
			this.x = x;
			buffer.append( moves ).append( lastMove );
			hammingDist = hamming( state );
		}

		@Override
		public int compareTo( NinePuzzle o ) {
			return hammingDist - o.hammingDist;
		}

		private int hamming( char[] state ) {
			int ham = 0;

			for ( int i = 0; i < state.length; ++i ) {
				if ( state[i] != WINNER[i] ) {
					++ham;
				}
			}

			return ham;
		}

		public Collection<NinePuzzle> move() {
			Collection<NinePuzzle> moves = new ArrayList<NinePuzzle>();
			Move move = Move.get( x );
			String moveStr = buffer.toString();

			for ( int i = 0; i < move.moveFrom.length; ++i ) {
				char[] next = new char[ 9 ];
				System.arraycopy( state, 0, next, 0, 9 );
				next[x] = state[move.moveFrom[i]];
				next[move.moveFrom[i]] = 'x';

				moves.add( new NinePuzzle( next, move.moveFrom[i], moveStr, move.desc[i] ) );
			}

			return moves;
		}

		public boolean winner() {
			return hammingDist == 0;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( state );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			NinePuzzle other = (NinePuzzle) obj;
			if ( !Arrays.equals( state, other.state ) )
				return false;
			return true;
		}

	}

	private static enum Move {
		A( new int[] { 1, 3 }, new char[] { 'r', 'd' } ),
		B( new int[] { 0, 2, 4 }, new char[] { 'l', 'r', 'd' } ),
		C( new int[] { 1, 5 }, new char[] { 'l', 'd' } ),
		D( new int[] { 0, 4, 6 }, new char[] { 'u', 'r', 'd' } ),
		E( new int[] { 1, 3, 5, 7 }, new char[] { 'u', 'l', 'r', 'd' } ),
		F( new int[] { 2, 4, 8 }, new char[] { 'u', 'l', 'd' } ),
		G( new int[] { 3, 7 }, new char[] { 'u', 'r' } ),
		H( new int[] { 4, 6, 8 }, new char[] { 'u', 'l', 'r' } ),
		I( new int[] { 5, 7 }, new char[] { 'u', 'l' } );

		public static Move get( int idx ) {
			return moves[idx];
		}

		private int[] moveFrom;
		private char[] desc;

		private Move( int[] moveFrom, char[] desc ) {
			this.moveFrom = moveFrom;
			this.desc = desc;
		}

		private static final Move[] moves = Move.values();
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
