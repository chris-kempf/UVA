package com.kempf.uva10582;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private int sols;
	protected int maxRow;
	protected int maxCol;
	private Set<Solution> solSet = new HashSet<Solution>();
	private boolean[][] seen;
	private LabrynthPiece[][] labrynth;

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 8096 );
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int rows = reader.nextInt();
			int cols = reader.nextInt();

			labrynth = loadLabrynth( reader, rows, cols );
			sols = 0;

			if ( rows == 1 && cols == 1 ) {
				sols = LabrynthPiece.rotationsFirstLast( labrynth[0][0] ).length;
				if ( sols == 4 ) {
					sols = 2;
				}
			} else {
				maxRow = rows - 1;
				maxCol = cols - 1;
				solSet.clear();
				seen = new boolean[ rows ][ cols ];

				for ( LabrynthPiece start : LabrynthPiece.rotationsFirstLast( labrynth[0][0] ) ) {
					labrynth[0][0] = start;
					backtrack( new Coord( 0, 0 ) );
				}

				sols = solSet.size();
			}

			buffer.append( "Number of solutions: " ).append( sols ).append( '\n' );
		}

		System.out.print( buffer );
	}

	protected void backtrack( Coord cur ) {
		if ( cur.terminal() ) {
			pluckSolution();
		} else if ( !seen[cur.r][cur.c] ) {
			seen[cur.r][cur.c] = true;
			LabrynthPiece piece = labrynth[cur.r][cur.c];
			Coord right = cur.right();

			if ( right.onBoard() && !seen[right.r][right.c] ) {
				LabrynthPiece originalRight = labrynth[right.r][right.c];

				for ( LabrynthPiece rightRotation : LabrynthPiece.rotations( originalRight ) ) {
					if ( piece.connectsRight() && rightRotation.connectsLeft() ) {
						labrynth[right.r][right.c] = rightRotation;
						backtrack( right );
					}
				}

				labrynth[right.r][right.c] = originalRight;
			}

			Coord below = cur.below();
			if ( below.onBoard() && !seen[below.r][below.c] ) {
				LabrynthPiece originalBelow = labrynth[below.r][below.c];

				for ( LabrynthPiece belowRotation : LabrynthPiece.rotations( originalBelow ) ) {
					if ( piece.connectsBelow() && belowRotation.connectsAbove() ) {
						labrynth[below.r][below.c] = belowRotation;
						backtrack( below );
					}
				}

				labrynth[below.r][below.c] = originalBelow;
			}

			Coord left = cur.left();
			if ( left.onBoard() && !seen[left.r][left.c] ) {
				LabrynthPiece originalLeft = labrynth[left.r][left.c];

				for ( LabrynthPiece leftRotation : LabrynthPiece.rotations( originalLeft ) ) {
					if ( piece.connectsLeft() && leftRotation.connectsRight() ) {
						labrynth[left.r][left.c] = leftRotation;
						backtrack( left );
					}
				}

				labrynth[left.r][left.c] = originalLeft;
			}

			Coord above = cur.above();
			if ( above.onBoard() && !seen[above.r][above.c] ) {
				LabrynthPiece originalAbove = labrynth[above.r][above.c];

				for ( LabrynthPiece aboveRotation : LabrynthPiece.rotations( originalAbove ) ) {
					if ( piece.connectsAbove() && aboveRotation.connectsBelow() ) {
						labrynth[above.r][above.c] = aboveRotation;
						backtrack( above );
					}
				}

				labrynth[above.r][above.c] = originalAbove;
			}

			seen[cur.r][cur.c] = false;
		}
	}

	private void pluckSolution() {
		Solution sol = new Solution();

		for ( int r = 0; r <= maxRow; ++r ) {
			for ( int c = 0; c <= maxCol; ++c ) {
				if ( seen[r][c] ) {
					sol.addCoord( new Coord( r, c ) );
				}
			}
		}

		solSet.add( sol );
	}

	private LabrynthPiece[][] loadLabrynth( InputReader reader, int rows, int cols ) throws IOException {
		int loadedRow = 0;
		LabrynthPiece[][] labrynth = new LabrynthPiece[ rows ][];

		int lines = rows * 4 + 1;
		String[] fullRow = new String[ 3 ];
		int ridx = 0;
		String nextLine;

		for ( int line = 0; line < lines; ++line ) {
			nextLine = reader.readln();

			if ( line % 4 == 0 ) {
				if ( ridx != 0 ) {
					labrynth[loadedRow++] = loadRow( fullRow, cols );
				}

				ridx = 0;
			} else {
				fullRow[ridx++] = nextLine;
			}
		}

		return labrynth;
	}

	private LabrynthPiece[] loadRow( String[] row, int cols ) {
		LabrynthPiece[] labRow = new LabrynthPiece[ cols ];
		int len = row[0].length();

		for ( int start = 1; start < len; start += 4 ) {
			if ( row[1].charAt( start ) == '*' && row[1].charAt( start + 1 ) == '*' && row[1].charAt( start + 2 ) == '*' ) {
				labRow[start / 4] = LabrynthPiece.HorBar;
			} else if ( row[0].charAt( start + 1 ) == '*' && row[1].charAt( start + 1 ) == '*' && row[2].charAt( start + 1 ) == '*' ) {
				labRow[start / 4] = LabrynthPiece.VertBar;
			} else if ( row[1].charAt( start ) == '*' && row[0].charAt( start + 1 ) == '*' ) {
				labRow[start / 4] = LabrynthPiece.UpperLeftCorner;
			} else if ( row[1].charAt( start ) == '*' && row[2].charAt( start + 1 ) == '*' ) {
				labRow[start / 4] = LabrynthPiece.LowerLeftCorner;
			} else if ( row[1].charAt( start + 2 ) == '*' && row[0].charAt( start + 1 ) == '*' ) {
				labRow[start / 4] = LabrynthPiece.UpperRightCorner;
			} else if ( row[1].charAt( start + 2 ) == '*' && row[2].charAt( start + 1 ) == '*' ) {
				labRow[start / 4] = LabrynthPiece.LowerRightCorner;
			} else {
				labRow[start / 4] = LabrynthPiece.Empty;
			}
		}

		return labRow;
	}

	private static class Solution {
		private Set<Coord> coords = new HashSet<Coord>();

		public void addCoord( Coord c ) {
			coords.add( c );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( coords == null ) ? 0 : coords.hashCode() );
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
			Solution other = (Solution) obj;
			if ( coords == null ) {
				if ( other.coords != null )
					return false;
			} else if ( !coords.equals( other.coords ) )
				return false;
			return true;
		}

	}

	private class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public boolean terminal() {
			return r == maxRow && c == maxCol;
		}

		public boolean onBoard() {
			return r >= 0 && r <= maxRow && c >= 0 && c <= maxCol;
		}

		public Coord above() {
			return new Coord( r - 1, c );
		}

		public Coord left() {
			return new Coord( r, c - 1 );
		}

		public Coord below() {
			return new Coord( r + 1, c );
		}

		public Coord right() {
			return new Coord( r, c + 1 );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + c;
			result = prime * result + r;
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
			if ( c != other.c )
				return false;
			if ( r != other.r )
				return false;
			return true;
		}

	}

	protected static enum LabrynthPiece {
		Empty {
			@Override
			public boolean connectsRight() {
				return false;
			}

			@Override
			public boolean connectsLeft() {
				return false;
			}

			@Override
			public boolean connectsAbove() {
				return false;
			}

			@Override
			public boolean connectsBelow() {
				return false;
			}
		},
		VertBar {
			@Override
			public boolean connectsRight() {
				return false;
			}

			@Override
			public boolean connectsLeft() {
				return false;
			}

			@Override
			public boolean connectsAbove() {
				return true;
			}

			@Override
			public boolean connectsBelow() {
				return true;
			}
		},
		HorBar {
			@Override
			public boolean connectsRight() {
				return true;
			}

			@Override
			public boolean connectsLeft() {
				return true;
			}

			@Override
			public boolean connectsAbove() {
				return false;
			}

			@Override
			public boolean connectsBelow() {
				return false;
			}
		},
		LowerLeftCorner {
			@Override
			public boolean connectsRight() {
				return false;
			}

			@Override
			public boolean connectsLeft() {
				return true;
			}

			@Override
			public boolean connectsAbove() {
				return false;
			}

			@Override
			public boolean connectsBelow() {
				return true;
			}
		},
		UpperLeftCorner {
			@Override
			public boolean connectsRight() {
				return false;
			}

			@Override
			public boolean connectsLeft() {
				return true;
			}

			@Override
			public boolean connectsAbove() {
				return true;
			}

			@Override
			public boolean connectsBelow() {
				return false;
			}
		},
		UpperRightCorner {
			@Override
			public boolean connectsRight() {
				return true;
			}

			@Override
			public boolean connectsLeft() {
				return false;
			}

			@Override
			public boolean connectsAbove() {
				return true;
			}

			@Override
			public boolean connectsBelow() {
				return false;
			}
		},
		LowerRightCorner {
			@Override
			public boolean connectsRight() {
				return true;
			}

			@Override
			public boolean connectsLeft() {
				return false;
			}

			@Override
			public boolean connectsAbove() {
				return false;
			}

			@Override
			public boolean connectsBelow() {
				return true;
			}
		};

		public abstract boolean connectsRight();

		public abstract boolean connectsLeft();

		public abstract boolean connectsAbove();

		public abstract boolean connectsBelow();

		public static boolean isCornerPiece( LabrynthPiece piece ) {
			switch ( piece ) {
				case LowerLeftCorner :
				case UpperLeftCorner :
				case UpperRightCorner :
				case LowerRightCorner :
					return true;
				default:
					return false;
			}
		}

		public static boolean isBar( LabrynthPiece piece ) {
			switch ( piece ) {
				case VertBar :
				case HorBar :
					return true;
				default:
					return false;
			}
		}

		public static LabrynthPiece[] rotationsFirstLast( LabrynthPiece piece ) {
			switch ( piece ) {
				case VertBar :
				case HorBar :
					return bars;
				case Empty :
					return empty;
				default:
					return cornersFirstLast;
			}
		}

		public static LabrynthPiece[] rotations( LabrynthPiece piece ) {
			switch ( piece ) {
				case VertBar :
				case HorBar :
					return bars;
				case Empty :
					return empty;
				default:
					return corners;
			}
		}

		public static String[] getPieceDescriptor( LabrynthPiece piece ) {
			switch ( piece ) {
				case Empty :
					return emptyP;
				case VertBar :
					return hbarP;
				case HorBar :
					return vbarP;
				case LowerLeftCorner :
					return llP;
				case UpperLeftCorner :
					return ulP;
				case UpperRightCorner :
					return urP;
				case LowerRightCorner :
					return lrP;
			}

			return null;
		}

		private static String[] emptyP = new String[] { "   ", "   ", "   " };
		private static String[] hbarP = new String[] { "   ", "***", "   " };
		private static String[] vbarP = new String[] { " * ", " * ", " * " };
		private static String[] llP = new String[] { "   ", "** ", " * " };
		private static String[] ulP = new String[] { " * ", "** ", "   " };
		private static String[] urP = new String[] { " * ", " **", "   " };
		private static String[] lrP = new String[] { "   ", " **", " * " };

		private static LabrynthPiece[] empty = new LabrynthPiece[ 0 ];
		private static LabrynthPiece[] bars = new LabrynthPiece[] { LabrynthPiece.VertBar, LabrynthPiece.HorBar };
		private static LabrynthPiece[] corners = new LabrynthPiece[] { LabrynthPiece.UpperLeftCorner, LabrynthPiece.LowerLeftCorner,
				LabrynthPiece.LowerRightCorner, LabrynthPiece.UpperRightCorner };
		private static LabrynthPiece[] cornersFirstLast = new LabrynthPiece[] { LabrynthPiece.LowerLeftCorner, LabrynthPiece.UpperRightCorner,
				LabrynthPiece.UpperLeftCorner, LabrynthPiece.LowerRightCorner };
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
