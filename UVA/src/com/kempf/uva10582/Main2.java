package com.kempf.uva10582;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private int sols;
	protected int maxRow;
	protected int maxCol;

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 8096 );
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int rows = reader.nextInt();
			int cols = reader.nextInt();

			LabrynthPiece[][] labrynth = loadLabrynth( reader, rows, cols );
			sols = 0;

			if ( rows == 1 && cols == 1 ) {
				sols = LabrynthPiece.rotationsFirstLast( labrynth[0][0] ).length;
			} else {
				maxRow = rows - 1;
				maxCol = cols - 1;

				for ( LabrynthPiece start : LabrynthPiece.rotationsFirstLast( labrynth[0][0] ) ) {
					labrynth[0][0] = start;
					backtrack( labrynth, 0, 0 );
				}
			}

			buffer.append( "Number of solutions: " ).append( sols ).append( '\n' );
		}

		System.out.print( buffer );
	}

	protected void backtrack( LabrynthPiece[][] labrynth, int r, int c ) {
		if ( r == maxRow && c == maxCol ) {
			LabrynthPiece copy = labrynth[r][c];

			for ( LabrynthPiece piece : LabrynthPiece.rotationsFirstLast( copy ) ) {
				labrynth[r][c] = piece;

				if ( isSolution( labrynth ) ) {
					++sols;
				}
			}

			labrynth[r][c] = copy;
		} else {
			LabrynthPiece cur = labrynth[r][c];

			if ( cur.connectsBelow() && r + 1 <= maxRow ) {
				for ( LabrynthPiece piece : LabrynthPiece.rotations( labrynth[r + 1][c] ) ) {
					if ( piece.connectsAbove() ) {
						labrynth[r + 1][c] = piece;
						backtrack( labrynth, r + 1, c );
						labrynth[r][c] = cur;
					}
				}
			} else if ( cur.connectsRight() && c + 1 <= maxCol ) {
				for ( LabrynthPiece piece : LabrynthPiece.rotations( labrynth[r][c + 1] ) ) {
					if ( piece.connectsLeft() ) {
						labrynth[r][c + 1] = piece;
						backtrack( labrynth, r, c + 1 );
						labrynth[r][c] = cur;
					}
				}
			}
		}
	}

	protected boolean isSolution( LabrynthPiece[][] labrynth ) {
		boolean moved = true;
		int r = 0;
		int c = 0;
		boolean[][] seen = new boolean[ maxRow + 1 ][ maxCol + 1 ];

		while ( r <= maxRow && c <= maxCol && moved ) {
			moved = false;
			LabrynthPiece cur = labrynth[r][c];
			seen[r][c] = true;

			int rowBelow = r + 1;
			if ( rowBelow <= maxRow && cur.connectsBelow() && labrynth[rowBelow][c].connectsAbove() && !seen[rowBelow][c] ) {
				moved = true;
				++r;
			}

			int columnRight = c + 1;
			if ( columnRight <= maxCol && cur.connectsRight() && labrynth[r][columnRight].connectsLeft() && !seen[r][columnRight] ) {
				moved = true;
				++c;
			}

			int columnLeft = c - 1;
			if ( columnLeft >= 0 && cur.connectsLeft() && labrynth[r][columnLeft].connectsRight() && !seen[r][columnLeft] ) {
				moved = true;
				--c;
			}

			int rowAbove = r - 1;
			if ( rowAbove >= 0 && cur.connectsAbove() && labrynth[rowAbove][c].connectsBelow() && !seen[rowAbove][c] ) {
				moved = true;
				--r;
			}

			if ( r == maxRow && c == maxCol ) {
				break;
			}
		}

		if ( r == maxRow && c == maxCol ) {
			return labrynth[r][c].connectsBelow() || labrynth[r][c].connectsRight();
		}

		return false;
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
		private static LabrynthPiece[] cornersFirstLast = new LabrynthPiece[] { LabrynthPiece.LowerLeftCorner, LabrynthPiece.UpperRightCorner };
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
		Main2 solver = new Main2();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
