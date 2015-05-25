package com.kempf.uva439;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String start;

		while ( ( start = reader.next() ) != null ) {
			Coord startCoord = Coord.fromBoardLoc( start );
			Coord endCoord = Coord.fromBoardLoc( reader.next() );

			int[][] dists = new int[ 8 ][ 8 ];
			for ( int i = 0; i < dists.length; ++i ) {
				Arrays.fill( dists[i], Integer.MAX_VALUE );
			}

			dists[startCoord.r][startCoord.c] = 0;
			Stack<Move> moves = new Stack<Move>();
			moves.add( new Move( 0, startCoord ) );
			while ( !moves.isEmpty() ) {
				Move next = moves.pop();

				for ( Move knight : next.next() ) {
					if ( knight.moves < dists[knight.loc.r][knight.loc.c] ) {
						dists[knight.loc.r][knight.loc.c] = knight.moves;
						moves.push( knight );
					}
				}
			}

			System.out.println( String.format( "To get from %s to %s takes %d knight moves.", startCoord.name, endCoord.name,
					dists[endCoord.r][endCoord.c] ) );
		}
	}

	private static class Move {
		private static int[] dr = new int[] { 2, 1, -1, -2, -2, -1, 1, 2 };
		private static int[] dc = new int[] { 1, 2, 2, 1, -1, -2, -2, -1 };

		private int moves;
		private Coord loc;

		public Move( int moves, Coord loc ) {
			this.moves = moves;
			this.loc = loc;
		}

		private List<Move> next() {
			List<Move> moves = new ArrayList<Move>();

			for ( int i = 0; i < dr.length; ++i ) {
				int nr = loc.r + dr[i];
				int nc = loc.c + dc[i];

				if ( nr >= 0 && nr < 8 && nc >= 0 && nc < 8 ) {
					moves.add( new Move( this.moves + 1, new Coord( nr, nc ) ) );
				}
			}

			return moves;
		}

	}

	private static class Coord {
		private int r;
		private int c;
		private String name;

		public static Coord fromBoardLoc( String boardLoc ) {
			return new Coord( boardLoc.charAt( 1 ) - '1', boardLoc.charAt( 0 ) - 'a', boardLoc );
		}

		public Coord( int r, int c, String name ) {
			this( r, c );
			this.name = name;
		}

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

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
