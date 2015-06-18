package com.kempf.uva11760;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	private static int[] dr = new int[] { -1, 0, 1, 0 };
	private static int[] dc = new int[] { 0, -1, 0, 1 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseId = 1;

		while ( true ) {
			int R = reader.nextInt();
			int C = reader.nextInt();
			int N = reader.nextInt();

			if ( R == 0 && C == 0 && N == 0 ) {
				break;
			}

			List<Coord> setters = new ArrayList<Coord>();
			for ( int i = 0; i < N; ++i ) {
				setters.add( new Coord( reader.nextInt(), reader.nextInt() ) );
			}

			boolean arifEscapedAll = false;
			for ( Coord coord : getArifCoords( new Coord( reader.nextInt(), reader.nextInt() ), R, C ) ) {
				boolean arifEscaped = true;

				for ( Coord setter : setters ) {
					if ( setter.canAttack( coord ) ) {
						arifEscaped = false;
						break;
					}
				}

				if ( arifEscaped ) {
					arifEscapedAll = true;
					break;
				}
			}

			if ( arifEscapedAll ) {
				System.out.println( String.format( "Case %d: Escaped again! More 2D grid problems!", caseId ) );
			} else {
				System.out.println( String.format( "Case %d: Party time! Let's find a restaurant!", caseId ) );
			}

			++caseId;
		}
	}

	private List<Coord> getArifCoords( Coord start, int R, int C ) {
		List<Coord> coords = new ArrayList<Coord>();
		coords.add( start );

		for ( int i = 0; i < dr.length; ++i ) {
			Coord coord = new Coord( start.row + dr[i], start.col + dc[i] );

			if ( coord.inBounds( R, C ) ) {
				coords.add( coord );
			}
		}

		return coords;
	}

	private static class Coord {
		private int row;
		private int col;

		public Coord( int row, int col ) {
			this.row = row;
			this.col = col;
		}

		public boolean inBounds( int R, int C ) {
			return row >= 0 && row < R && col >= 0 && col < C;
		}

		public boolean canAttack( Coord arif ) {
			return row == arif.row || col == arif.col;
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
