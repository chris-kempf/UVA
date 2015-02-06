package com.kempf.uva141;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int N = Integer.parseInt( data.nextToken() );

			if ( N == 0 ) {
				break;
			}

			Board game = new Board( N );
			List<Board> previousConfigs = new ArrayList<Board>();
			previousConfigs.add( new Board( game ) );
			Player currentPlayer = Player.One;
			boolean somebodyWon = false;

			for ( int moveNumber = 1, limit = 2 * N; moveNumber <= limit; ++moveNumber ) {
				input = Main.readln( 255 );

				if ( somebodyWon ) {
					continue;
				}

				data = new StringTokenizer( input );

				int row = Integer.parseInt( data.nextToken() );
				int col = Integer.parseInt( data.nextToken() );
				Move move = Move.fromString( data.nextToken() );
				game.move( row, col, move );

				if ( repeatedBoard( previousConfigs, game ) ) {
					Player winner = Player.next( currentPlayer );
					System.out.println( "Player " + winner.getPlayerName() + " wins on move " + moveNumber );
					somebodyWon = true;
				}

				previousConfigs.add( new Board( game ) );
				currentPlayer = Player.next( currentPlayer );
			}

			if ( !somebodyWon ) {
				System.out.println( "Draw" );
			}
		}
	}

	private boolean repeatedBoard( List<Board> previousConfigs, Board game ) {
		for ( Board previous : previousConfigs ) {
			if ( game.isAnImage( previous ) ) {
				return true;
			}
		}

		return false;
	}

	private static enum Player {
		One( "1" ), Two( "2" );

		public static Player next( Player player ) {
			return player == One ? Two : One;
		}

		public String getPlayerName() {
			return name;
		}

		private String name;

		private Player( String name ) {
			this.name = name;
		}

	}

	private static enum Move {
		Add, Remove;

		public static Move fromString( String move ) {
			if ( move.equals( "+" ) ) {
				return Add;
			} else {
				return Remove;
			}
		}
	}

	private static class Board {
		private byte[][] board;

		public Board( int N ) {
			board = new byte[ N ][ N ];
		}

		public Board( Board other ) {
			int dimension = other.getDimension();
			board = new byte[ dimension ][ dimension ];

			for ( int i = 0; i < dimension; ++i ) {
				System.arraycopy( other.board[i], 0, board[i], 0, dimension );
			}
		}

		public boolean isAnImage( Board other ) {
			if ( this.equals( other ) ) {
				return true;
			}

			Board rotation = new Board( other );
			for ( int rot = 0; rot < 3; ++rot ) {
				rotation = rotate90Degrees( rotation );

				if ( this.equals( rotation ) ) {
					return true;
				}
			}

			return false;
		}

		public Board rotate90Degrees( Board other ) {
			Board rot = new Board( other.getDimension() );
			int dimension = other.getDimension();

			for ( int row = 0; row < dimension; ++row ) {
				for ( int col = 0; col < dimension; ++col ) {
					rot.board[col][dimension - row - 1] = other.board[row][col];
				}
			}

			return rot;
		}

		public int getDimension() {
			return board.length;
		}

		public void move( int row, int col, Move move ) {
			if ( move == Move.Add ) {
				board[row - 1][col - 1] = 1;
			} else {
				board[row - 1][col - 1] = 0;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( board );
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
			Board other = (Board) obj;
			if ( !Arrays.deepEquals( board, other.board ) )
				return false;
			return true;
		}

	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
