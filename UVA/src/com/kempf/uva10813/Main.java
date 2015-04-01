package com.kempf.uva10813;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;
		int games = Integer.parseInt( Main.readln().trim() );

		for ( int i = 0; i < games; ++i ) {
			int[][] card = new int[ 5 ][ 5 ];

			for ( int r = 0; r < 5; ++r ) {
				data = new StringTokenizer( readNextNonEmptyLine()  );

				for ( int c = 0; c < 5; ++c ) {
					if ( r == 2 && c == 2 ) {
						card[r][c] = -1;
					} else {
						card[r][c] = Integer.parseInt( data.nextToken() );
					}
				}
			}

			Bingo bingo = new Bingo( card );
			data = new StringTokenizer( Main.readln() );
			boolean won = false;
			for ( int j = 0; j < 75; ++j ) {
				if ( !data.hasMoreTokens() ) {
					data = new StringTokenizer( Main.readln() );
				}

				int next = Integer.parseInt( data.nextToken() );

				if ( !won ) {
					bingo.mark( next );

					if ( bingo.winner() ) {
						won = true;
						System.out.println( String.format( "BINGO after %d numbers announced", j + 1 ) );
					}
				}
			}
		}
	}

	private static final class Bingo {
		private int[][] card;

		public Bingo( int[][] card ) {
			this.card = card;
		}

		public boolean winner() {
			return wonCols() || wonRows() || wonDiag();
		}

		private boolean wonDiag() {
			int sumLR = 0;
			int sumRL = 0;

			for ( int i = 0; i < 5; ++i ) {
				sumLR += card[i][i];
				sumRL += card[i][4 - i];
			}

			return sumLR == -5 || sumRL == -5;
		}

		private boolean wonCols() {
			for ( int c = 0; c < 5; ++c ) {
				int sum = 0;

				for ( int r = 0; r < 5; ++r ) {
					sum += card[r][c];

					if ( sum >= 0 ) {
						break;
					}
				}

				if ( sum == -5 ) {
					return true;
				}
			}

			return false;
		}

		private boolean wonRows() {
			for ( int r = 0; r < 5; ++r ) {
				int sum = 0;

				for ( int c = 0; c < 5; ++c ) {
					sum += card[r][c];

					if ( sum >= 0 ) {
						break;
					}
				}

				if ( sum == -5 ) {
					return true;
				}
			}

			return false;
		}

		public void mark( int num ) {
			int col = getCol( num );

			for ( int r = 0; r < 5; ++r ) {
				if ( card[r][col] == num ) {
					card[r][col] = -1;
					return;
				}
			}
		}

		private int getCol( int num ) {
			if ( num <= 15 ) {
				return 0;
			} else if ( num <= 30 ) {
				return 1;
			} else if ( num <= 45 ) {
				return 2;
			} else if ( num <= 60 ) {
				return 3;
			} else {
				return 4;
			}
		}

	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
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
