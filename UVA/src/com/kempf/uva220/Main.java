package com.kempf.uva220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int games = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < games; ++i ) {
			Othello othello = new Othello( reader );
			othello.play( reader, buffer );
		}
	}

	private static class Othello {
		private static final int[] dr = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };
		private static final int[] dc = new int[] { 0, -1, -1, -1, 0, 1, 1, 1 };

		private Marker[][] board;
		private Player player;

		public Othello( InputReader reader ) {
			board = new Marker[ 8 ][ 8 ];

			for ( int i = 0; i < 8; ++i ) {
				String row = reader.next();

				for ( int j = 0, limit = row.length(); j < limit; ++j ) {
					board[i][j] = Marker.fromChar( row.charAt( j ) );
				}
			}

			player = "W".equals( reader.next() ) ? Player.White : Player.Black;
		}

		public void play( InputReader reader, StringBuilder buffer ) {
			String move;

			while ( !( move = reader.next() ).equals( "Q" ) ) {
				if ( move.equals( "L" ) ) {
					listMoves( buffer );
				} else {
					makeMove( new Square( move.charAt( 1 ) - '1', move.charAt( 2 ) - '1' ) );
				}
			}
		}

		private void makeMove( Square square ) {
			if ( validMove( square.row, square.col ) ) {
				claimSquare( square );
			} else {
				player = player.other();
				claimSquare( square );
			}

			player = player.other();
		}

		private void claimSquare( Square square ) {

		}

		private void listMoves( StringBuilder buffer ) {
			boolean atLeastOne = false;

			for ( int r = 0; r < 8; ++r ) {
				for ( int c = 0; c < 8; ++c ) {
					if ( validMove( r, c ) ) {
						if ( atLeastOne ) {
							buffer.append( ' ' );
						}

						buffer.append( new Square( r, c ).toString() );
						atLeastOne = true;
					}
				}
			}

			if ( !atLeastOne ) {
				buffer.append( "No legal move." );
			}

			buffer.append( '\n' );
		}

		private boolean validMove( int row, int col ) {
			if ( board[row][col] != Marker.Unset ) {
				return false;
			}

			Marker markerToBracket = player.other().getMarker();

			return true;
		}

		private Square bracket( Square start, int dr, int dc ) {
			for ( int del = 1; del < 8; ++del ) {
				
			}
			return null;
		}

		private boolean onBoard( int row, int col ) {
			return row >= 0 && row < 8 && col >= 0 && col < 8;
		}

	}

	private static class Square {
		private int row;
		private int col;

		public Square( int row, int col ) {
			this.row = row;
			this.col = col;
		}

		public String toString() {
			StringBuilder buffer = new StringBuilder( 8 );
			buffer.append( '(' ).append( row + 1 ).append( ',' ).append( col + 1 ).append( ')' );
			return buffer.toString();
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + col;
			result = prime * result + row;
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
			Square other = (Square) obj;
			if ( col != other.col )
				return false;
			if ( row != other.row )
				return false;
			return true;
		}

	}

	private static enum Marker {
		White,
		Black,
		Unset;

		public static Marker fromChar( char m ) {
			switch ( m ) {
				case 'W' :
					return White;
				case 'B' :
					return Black;
				default:
					return Unset;
			}
		}
	}

	private static enum Player {
		White {

			@Override
			public Player other() {
				return Black;
			}

			@Override
			public Marker getMarker() {
				return Marker.White;
			}

		},
		Black {

			@Override
			public Player other() {
				return White;
			}

			@Override
			public Marker getMarker() {
				return Marker.Black;
			}

		};

		public abstract Player other();

		public abstract Marker getMarker();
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
