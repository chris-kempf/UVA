package com.kempf.uva10582;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class CopyOfMain {
	private int sols;
	private Set<LabrynthSol> exacts = new HashSet<LabrynthSol>();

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
				exacts.clear();
				backtrack( labrynth, 0, 0, rows, cols );
				dump();
				sols = exacts.size();
			}

			buffer.append( "Number of solutions: " ).append( sols ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void dump() {
		int idx = 1;
		List<String[]> colsForRow = new ArrayList<String[]>();

		for ( LabrynthSol sol : exacts ) {
			System.out.println( idx++ );
			int maxr = sol.sol.length;
			int maxc = sol.sol[0].length;
			String bar = getBarForCs( maxc );

			System.out.println( bar );
			for ( int r = 0; r < maxr; ++r ) {
				colsForRow.clear();

				for ( int c = 0; c < maxc; ++c ) {
					colsForRow.add( LabrynthPiece.getPieceDescriptor( sol.sol[r][c] ) );
				}

				for ( int k = 0; k < 3; ++k ) {
					System.out.print( '+' );

					for ( int cidx = 0; cidx < maxc; ++cidx ) {
						System.out.print( colsForRow.get( cidx )[k] + '+' );
					}

					System.out.println();
				}

				System.out.println( bar );
			}

			System.out.println();
		}
	}

	private static String getBarForCs( int cs ) {
		String bar = "+";

		for ( int i = 0; i < cs; ++i ) {
			bar += "---+";
		}

		return bar;
	}

	private void backtrack( LabrynthPiece[][] labrynth, int row, int col, int maxRow, int maxCol ) {
		if ( row == maxRow - 1 && col == maxCol - 1 ) {
			if ( row - 1 >= 0 ) {
				LabrynthPiece above = labrynth[row - 1][col];

				for ( LabrynthPiece piece : LabrynthPiece.rotationsFirstLast( labrynth[row][col] ) ) {
					if ( LabrynthPiece.connectsAbove( above, piece ) ) {
						labrynth[row][col] = piece;
						exacts.add( new LabrynthSol( labrynth ) );
					}
				}
			}

			if ( col - 1 >= 0 ) {
				LabrynthPiece left = labrynth[row][col - 1];
				for ( LabrynthPiece piece : LabrynthPiece.rotationsFirstLast( labrynth[row][col] ) ) {
					if ( LabrynthPiece.connectsWithLeft( left, piece ) ) {
						labrynth[row][col] = piece;
						exacts.add( new LabrynthSol( labrynth ) );
					}
				}
			}
		} else if ( row == 0 && col == 0 ) {
			for ( LabrynthPiece piece : LabrynthPiece.rotationsFirstLast( labrynth[row][col] ) ) {
				labrynth[row][col] = piece;
				backtrack( labrynth, row + 1, col, maxRow, maxCol );
				backtrack( labrynth, row, col + 1, maxRow, maxCol );
			}
		} else if ( row > 0 && row < maxRow && col == 0 ) {
			for ( LabrynthPiece piece : LabrynthPiece.rotations( labrynth[row][col] ) ) {
				LabrynthPiece above = labrynth[row - 1][0];

				if ( LabrynthPiece.connectsAbove( above, piece ) ) {
					labrynth[row][col] = piece;
					backtrack( labrynth, row + 1, col, maxRow, maxCol );
					backtrack( labrynth, row, col + 1, maxRow, maxCol );
				}
			}
		} else if ( row == 0 && col > 0 && col < maxCol ) {
			for ( LabrynthPiece piece : LabrynthPiece.rotations( labrynth[row][col] ) ) {
				LabrynthPiece left = labrynth[0][col - 1];

				if ( LabrynthPiece.connectsWithLeft( left, piece ) ) {
					labrynth[row][col] = piece;
					backtrack( labrynth, row + 1, col, maxRow, maxCol );
					backtrack( labrynth, row, col + 1, maxRow, maxCol );
				}
			}
		} else if ( row > 0 && col > 0 && row < maxRow && col < maxCol ) {
			for ( LabrynthPiece piece : LabrynthPiece.rotations( labrynth[row][col] ) ) {
				LabrynthPiece above = labrynth[row - 1][col];
				LabrynthPiece left = labrynth[row][col - 1];

				if ( LabrynthPiece.connectsWithLeft( left, piece ) ) {
					labrynth[row][col] = piece;
					backtrack( labrynth, row, col + 1, maxRow, maxCol );
					backtrack( labrynth, row + 1, col, maxRow, maxCol );
				}

				if ( LabrynthPiece.connectsAbove( above, piece ) ) {
					labrynth[row][col] = piece;
					backtrack( labrynth, row, col + 1, maxRow, maxCol );
					backtrack( labrynth, row + 1, col, maxRow, maxCol );
				}
			}
		}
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

	protected static class LabrynthSol {
		private LabrynthPiece[][] sol;

		public LabrynthSol( LabrynthPiece[][] lab ) {
			sol = new LabrynthPiece[ lab.length ][ lab[0].length ];

			for ( int r = 0; r < lab.length; ++r ) {
				System.arraycopy( lab[r], 0, sol[r], 0, lab[0].length );
			}
		}

		@Override
		public int hashCode() {
			int result = 31;

			int maxr = sol.length;
			int maxc = sol[0].length;

			for ( int r = 0; r < maxr; ++r ) {
				for ( int c = 0; c < maxc; ++c ) {
					if ( sol[r][c] != null ) {
						result *= sol[r][c].hashCode();
					}
				}
			}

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
			LabrynthSol other = (LabrynthSol) obj;

			int maxr = sol.length;
			int maxc = sol[0].length;

			for ( int r = 0; r < maxr; ++r ) {
				for ( int c = 0; c < maxc; ++c ) {
					if ( sol[r][c] != other.sol[r][c] ) {
						return false;
					}
				}
			}

			return true;
		}
	}

	protected static enum LabrynthPiece {
		Empty,
		VertBar,
		HorBar,
		LowerLeftCorner,
		UpperLeftCorner,
		UpperRightCorner,
		LowerRightCorner;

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

		public static boolean connectsAbove( LabrynthPiece above, LabrynthPiece below ) {
			return ( above == LabrynthPiece.VertBar || above == LabrynthPiece.LowerLeftCorner || above == LabrynthPiece.LowerRightCorner )
					&& ( below == LabrynthPiece.VertBar || below == LabrynthPiece.UpperLeftCorner || below == LabrynthPiece.UpperRightCorner );
		}

		public static boolean connectsWithLeft( LabrynthPiece left, LabrynthPiece right ) {
			return ( left == LabrynthPiece.HorBar || left == LabrynthPiece.UpperRightCorner || left == LabrynthPiece.LowerRightCorner )
					&& ( right == LabrynthPiece.HorBar || right == LabrynthPiece.UpperLeftCorner || right == LabrynthPiece.LowerLeftCorner );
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
