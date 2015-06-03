package com.kempf.uva10452;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final char END = '#';
	private static final char START = '@';
	private static final String VALID_STEPS = "IEHOVA#";

	private String ans;
	private Set<Coord> seen = new HashSet<Coord>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		for ( int i = 0; i < cases; ++i ) {
			int m = reader.nextInt();
			int n = reader.nextInt();

			char[][] cobbles = new char[ m ][];
			for ( int j = 0; j < m; ++j ) {
				cobbles[j] = reader.next().toCharArray();
			}

			seen.clear();
			Step[] steps = new Step[ 64 ];
			backtrack( n, cobbles, getStart( cobbles[m - 1], m - 1 ), steps, 0 );
			System.out.println( ans );
		}
	}

	private Coord getStart( char[] row, int m ) {
		for ( int c = 0; c < row.length; ++c ) {
			if ( row[c] == START ) {
				return new Coord( m, c );
			}
		}

		return null;
	}

	private void backtrack( int maxCol, char[][] cobbles, Coord cur, Step[] steps, int stepNum ) {
		if ( cobbles[cur.row][cur.col] == END ) {
			processPath( steps, stepNum );
		} else {
			int left = cur.col - 1;

			if ( left >= 0 && validStep( cobbles[cur.row][left] ) ) {
				steps[stepNum] = Step.left;
				Coord next = new Coord( cur.row, left );

				if ( !seen.contains( next ) ) {
					seen.add( next );
					backtrack( maxCol, cobbles, next, steps, stepNum + 1 );
				}
			}

			int right = cur.col + 1;
			if ( right < maxCol && validStep( cobbles[cur.row][right] ) ) {
				steps[stepNum] = Step.right;
				Coord next = new Coord( cur.row, right );

				if ( !seen.contains( next ) ) {
					seen.add( next );
					backtrack( maxCol, cobbles, next, steps, stepNum + 1 );
				}
			}

			int forth = cur.row - 1;
			if ( forth >= 0 && validStep( cobbles[forth][cur.col] ) ) {
				steps[stepNum] = Step.forth;
				Coord next = new Coord( forth, cur.col );

				if ( !seen.contains( next ) ) {
					seen.add( next );
					backtrack( maxCol, cobbles, next, steps, stepNum + 1 );
				}
			}
		}
	}

	private boolean validStep( char cobble ) {
		return VALID_STEPS.indexOf( cobble ) != -1;
	}

	private void processPath( Step[] steps, int limit ) {
		StringBuilder buffer = new StringBuilder( 256 );

		for ( int i = 0; i < limit; ++i ) {
			buffer.append( steps[i] );

			if ( i < limit - 1 ) {
				buffer.append( ' ' );
			}
		}

		ans = buffer.toString();
	}

	private static enum Step {
		forth,
		left,
		right;
	}

	private static class Coord {
		private int row;
		private int col;

		public Coord( int row, int col ) {
			this.row = row;
			this.col = col;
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
			Coord other = (Coord) obj;
			if ( col != other.col )
				return false;
			if ( row != other.row )
				return false;
			return true;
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
