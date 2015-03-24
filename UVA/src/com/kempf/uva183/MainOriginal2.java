package com.kempf.uva183;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class MainOriginal2 {

	void solve() throws IOException {
		List<Bitmap> bitmaps = loadBitmaps();

		for ( Bitmap bitmap : bitmaps ) {
			System.out.println( String.format( "%s%4d%4d", bitmap.getOppositeRepresentationType().getName(), bitmap.getRows(), bitmap.getCols() ) );

			for ( String partialRep : bitmap.getOppositeRepresentation() ) {
				System.out.println( partialRep );
			}
		}
	}

	private List<Bitmap> loadBitmaps() throws IOException {
		List<Bitmap> bitmaps = new ArrayList<Bitmap>();

		StringBuilder buffer = new StringBuilder( 4000 );
		String lastBitmapConfig = null;
		String input = null;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			input = input.trim();

			if ( input.startsWith( "#" ) ) {
				bitmaps.add( createBitmap( lastBitmapConfig, buffer.toString() ) );
				break;
			}

			if ( input.matches( "^[D|B]\\s+\\d+\\s+\\d+" ) ) {
				if ( lastBitmapConfig != null ) {
					bitmaps.add( createBitmap( lastBitmapConfig, buffer.toString() ) );
				}

				lastBitmapConfig = input;
				buffer.setLength( 0 );
			} else {
				buffer.append( input.trim() );
			}
		}

		return bitmaps;
	}

	private Bitmap createBitmap( String config, String bitmapRep ) {
		StringTokenizer data = new StringTokenizer( config );
		BitmapRepresentation rep = BitmapRepresentation.fromString( data.nextToken() );
		int rows = Integer.parseInt( data.nextToken() );
		int cols = Integer.parseInt( data.nextToken() );

		if ( rep == BitmapRepresentation.Binary ) {
			return new BinaryBitmap( rows, cols, bitmapRep );
		} else {
			return new DecomposedBitmap( rows, cols, bitmapRep );
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = MainOriginal2.readln();

		while ( input.trim().isEmpty() ) {
			input = MainOriginal2.readln();
		}

		return input;
	}

	private static enum BitmapRepresentation {
		Binary( "B" ), Decomposed( "D" );

		public static BitmapRepresentation fromString( String rep ) {
			return "D".equals( rep ) ? Decomposed : Binary;
		}

		public String getName() {
			return name;
		}

		private String name;

		private BitmapRepresentation( String name ) {
			this.name = name;
		}
	}

	private static interface Bitmap {

		public int getRows();

		public int getCols();

		public String getRepresentation();

		public BitmapRepresentation getOppositeRepresentationType();

		public List<String> getOppositeRepresentation();

		public int getSize();

	}

	private static abstract class AbstractBitmap implements Bitmap {
		private int rows;
		private int cols;
		private String rep;

		public AbstractBitmap( int rows, int cols, String rep ) {
			this.rows = rows;
			this.cols = cols;
			this.rep = rep;
		}

		protected List<String> getPrintableRep( String rep ) {
			List<String> stringRep = new ArrayList<String>();

			int idx = 0;
			while ( idx < rep.length() ) {
				if ( idx + 50 > rep.length() ) {
					stringRep.add( rep.substring( idx ) );
				} else {
					stringRep.add( rep.substring( idx, idx + 50 ) );
				}

				idx += 50;
			}

			return stringRep;
		}

		@Override
		public int getSize() {
			return rows * cols;
		}

		@Override
		public int getRows() {
			return rows;
		}

		@Override
		public int getCols() {
			return cols;
		}

		@Override
		public String getRepresentation() {
			return rep;
		}

	}

	private static class BinaryBitmap extends AbstractBitmap {
		private static BinaryBitmap EMPTY_MAP = new BinaryBitmap( 0, 0, "" );
		private String decomposedBitmap = "";

		public BinaryBitmap( int rows, int cols, String rep ) {
			super( rows, cols, rep );

			init();
		}

		@Override
		public BitmapRepresentation getOppositeRepresentationType() {
			return BitmapRepresentation.Decomposed;
		}

		@Override
		public List<String> getOppositeRepresentation() {
			return getPrintableRep( decomposedBitmap );
		}

		private void init() {
			decomposedBitmap = decompose();
		}

		private String decompose() {
			if ( isDecomposed() ) {
				if ( getSize() == 0 ) {
					return "";
				} else {
					return getRepresentation().substring( 0, 1 );
				}
			} else {
				return "D" + BinaryBitmapQuadrant.getBitmapForQuadrant( this, BinaryBitmapQuadrant.UpperLeft ).decompose()
						+ BinaryBitmapQuadrant.getBitmapForQuadrant( this, BinaryBitmapQuadrant.UpperRight ).decompose()
						+ BinaryBitmapQuadrant.getBitmapForQuadrant( this, BinaryBitmapQuadrant.LowerLeft ).decompose()
						+ BinaryBitmapQuadrant.getBitmapForQuadrant( this, BinaryBitmapQuadrant.LowerRight ).decompose();
			}
		}

		private boolean isDecomposed() {
			return this.equals( EMPTY_MAP ) || getZeroCount() == getSize() || getOneCount() == getSize();
		}

		private int getCharCount( String rep, char bit ) {
			int count = 0;

			for ( char c : rep.toCharArray() ) {
				if ( c == bit ) {
					++count;
				}
			}

			return count;
		}

		private int getZeroCount() {
			return getCharCount( getRepresentation(), '0' );
		}

		private int getOneCount() {
			return getCharCount( getRepresentation(), '1' );
		}

		private static enum BinaryBitmapQuadrant {
			UpperLeft, UpperRight, LowerLeft, LowerRight;

			public static BinaryBitmap getBitmapForQuadrant( Bitmap bitmap, BinaryBitmapQuadrant quad ) {
				switch ( quad ) {
					case UpperLeft :
						return getUpperLeft( bitmap );
					case UpperRight :
						return getUpperRight( bitmap );
					case LowerLeft :
						return getLowerLeft( bitmap );
					default:
						return getLowerRight( bitmap );
				}
			}

			private static BinaryBitmap getUpperLeft( Bitmap bitmap ) {
				return getBitmapFromMetadata( bitmap, BitmapSizeByQuadrant.getMetadata( bitmap, BitmapSizeByQuadrant.UL ) );
			}

			private static BinaryBitmap getUpperRight( Bitmap bitmap ) {
				return getBitmapFromMetadata( bitmap, BitmapSizeByQuadrant.getMetadata( bitmap, BitmapSizeByQuadrant.UR ) );
			}

			private static BinaryBitmap getLowerLeft( Bitmap bitmap ) {
				return getBitmapFromMetadata( bitmap, BitmapSizeByQuadrant.getMetadata( bitmap, BitmapSizeByQuadrant.LL ) );
			}

			private static BinaryBitmap getLowerRight( Bitmap bitmap ) {
				return getBitmapFromMetadata( bitmap, BitmapSizeByQuadrant.getMetadata( bitmap, BitmapSizeByQuadrant.LR ) );
			}

			private static BinaryBitmap getBitmapFromMetadata( Bitmap bitmap, BitmapMetadata size ) {
				if ( size.isEmpty() ) {
					return EMPTY_MAP;
				}

				String originalRep = bitmap.getRepresentation();
				StringBuilder buffer = new StringBuilder( 128 );

				for ( int row = size.getRowStartIdx(); row < size.getRowEndIdx(); ++row ) {
					for ( int col = size.getColStartIdx(); col < size.getColEndIdx(); ++col ) {
						buffer.append( originalRep.charAt( row * size.getOriginalCols() + col ) );
					}
				}

				return new BinaryBitmap( size.getRows(), size.getCols(), buffer.toString() );
			}
		}

	}

	private static class BitmapMetadata {
		private final int originalCols;
		private final int rows;
		private final int cols;
		private final int rowStartIdx;
		private final int colStartIdx;
		private final int rowEndIdx;
		private final int colEndIdx;
		private final int size;

		public BitmapMetadata( int originalCols, int rows, int cols, int rowStartIdx, int colStartIdx, int rowEndIdx, int colEndIdx ) {
			this.originalCols = originalCols;
			this.rows = rows;
			this.cols = cols;
			this.rowStartIdx = rowStartIdx;
			this.colStartIdx = colStartIdx;
			this.rowEndIdx = rowEndIdx;
			this.colEndIdx = colEndIdx;
			size = rows * cols;
		}

		public boolean isEmpty() {
			return size == 0;
		}

		public int getOriginalCols() {
			return originalCols;
		}

		public int getRows() {
			return rows;
		}

		public int getCols() {
			return cols;
		}

		public int getRowStartIdx() {
			return rowStartIdx;
		}

		public int getColStartIdx() {
			return colStartIdx;
		}

		public int getRowEndIdx() {
			return rowEndIdx;
		}

		public int getColEndIdx() {
			return colEndIdx;
		}

	}

	private static enum BitmapSizeByQuadrant {
		UL, UR, LL, LR;

		public static BitmapSizeByQuadrant[] getReverseOrder() {
			return new BitmapSizeByQuadrant[] { LR, LL, UR, UL };
		}

		public static BitmapMetadata getMetadata( Bitmap bitmap, BitmapSizeByQuadrant quadrant ) {
			if ( quadrant == BitmapSizeByQuadrant.UL ) {
				int rows = bitmap.getRows() / 2 + bitmap.getRows() % 2;
				int cols = bitmap.getCols() / 2 + bitmap.getCols() % 2;
				return new BitmapMetadata( bitmap.getCols(), rows, cols, 0, 0, rows, cols );
			} else if ( quadrant == BitmapSizeByQuadrant.UR ) {
				int rows = bitmap.getRows() / 2 + bitmap.getRows() % 2;
				int cols = bitmap.getCols() / 2;
				return new BitmapMetadata( bitmap.getCols(), rows, cols, 0, bitmap.getCols() / 2 + bitmap.getCols() % 2, rows, bitmap.getCols() );
			} else if ( quadrant == BitmapSizeByQuadrant.LL ) {
				int rows = bitmap.getRows() / 2;
				int cols = bitmap.getCols() / 2 + bitmap.getCols() % 2;
				return new BitmapMetadata( bitmap.getCols(), rows, cols, bitmap.getRows() / 2 + bitmap.getRows() % 2, 0, bitmap.getRows(),
						bitmap.getCols() / 2 + bitmap.getCols() % 2 );
			} else {
				int rows = bitmap.getRows() / 2;
				int cols = bitmap.getCols() / 2;
				return new BitmapMetadata( bitmap.getCols(), rows, cols, bitmap.getRows() / 2 + bitmap.getRows() % 2, bitmap.getCols() / 2
						+ bitmap.getCols() % 2, bitmap.getRows(), bitmap.getCols() );
			}
		}
	}

	private static class DecomposedBitmap extends AbstractBitmap {
		private String binaryBitmap = "";
		private int repIdx = 0;

		public DecomposedBitmap( int rows, int cols, String rep ) {
			super( rows, cols, rep );

			init();
		}

		@Override
		public BitmapRepresentation getOppositeRepresentationType() {
			return BitmapRepresentation.Binary;
		}

		@Override
		public List<String> getOppositeRepresentation() {
			return getPrintableRep( binaryBitmap );
		}

		private void init() {
			binaryBitmap = getBinaryRep();
		}

		private String getBinaryRep() {
			String decompRep = this.getRepresentation();
			if ( decompRep.length() == 1 ) {
				return fill();
			}

			repIdx = 1;
			DecomposedBitmap ul = getDecomposedBitmap( BitmapSizeByQuadrant.UR );
			DecomposedBitmap ur = getDecomposedBitmap( BitmapSizeByQuadrant.UL );
			DecomposedBitmap ll = getDecomposedBitmap( BitmapSizeByQuadrant.LL );
			DecomposedBitmap lr = getDecomposedBitmap( BitmapSizeByQuadrant.LR );

			return getBitString( combine( ul, ur, ll, lr ) );
		}

		private String fill() {
			char fillChar = this.getRepresentation().charAt( 0 );
			int rows = this.getRows();
			int cols = this.getCols();
			char[][] grid = new char[ rows ][ cols ];

			for ( int r = 0; r < rows; ++r ) {
				for ( int c = 0; c < cols; ++c ) {
					grid[r][c] = fillChar;
				}
			}

			return getBitString( grid );
		}

		private char[][] combine( DecomposedBitmap ul, DecomposedBitmap ur, DecomposedBitmap ll, DecomposedBitmap lr ) {
			int rows = ul.getRows() + ll.getRows();
			int cols = ul.getCols() + ur.getCols();
			char[][] bits = new char[ rows ][ cols ];

			addToGrid( ul.binaryBitmap, 0, ul.getCols(), 0, ul.getRows(), bits );
			addToGrid( ur.binaryBitmap, ul.getCols(), cols, 0, ur.getRows(), bits );
			addToGrid( ll.binaryBitmap, 0, ll.getCols(), ul.getRows(), rows, bits );
			addToGrid( lr.binaryBitmap, ll.getCols(), cols, ur.getRows(), rows, bits );

			return bits;
		}

		private void addToGrid( String decomposedRep, int startCol, int endCol, int startRow, int endRow, char[][] bits ) {
			int idx = 0;

			for ( int row = startRow; row < endRow; ++row ) {
				for ( int col = startCol; col < endCol; ++col ) {
					bits[row][col] = decomposedRep.charAt( idx++ );
				}
			}
		}

		private DecomposedBitmap getDecomposedBitmap( BitmapSizeByQuadrant quadrant ) {
			String rep = this.getRepresentation();
			BitmapMetadata metadata = BitmapSizeByQuadrant.getMetadata( this, quadrant );
			int startRepIdx = repIdx;
			Stack<BitmapMetadata> metadataStack = new Stack<BitmapMetadata>();
			metadataStack.push( metadata );

			while ( !metadataStack.isEmpty() ) {
				BitmapMetadata currentMetadata = null;

				do {
					currentMetadata = metadataStack.pop();

					if ( currentMetadata.isEmpty() ) {
						currentMetadata = null;
					}
				} while ( currentMetadata == null && !metadataStack.isEmpty() );

				if ( currentMetadata == null ) {
					break;
				}

				if ( rep.charAt( repIdx ) == 'D' ) {
					Bitmap currentLevel = new DecomposedBitmap( currentMetadata.getRows(), currentMetadata.getCols(), rep );

					for ( BitmapSizeByQuadrant quad : BitmapSizeByQuadrant.getReverseOrder() ) {
						metadataStack.push( BitmapSizeByQuadrant.getMetadata( currentLevel, quad ) );
					}
				} else {
					++repIdx;
				}
			}

			return new DecomposedBitmap( metadata.getRows(), metadata.getCols(), rep.substring( startRepIdx, repIdx ) );
		}

		private String getBitString( char[][] bits ) {
			StringBuilder buffer = new StringBuilder( this.getRows() * this.getCols() );

			for ( int r = 0; r < this.getRows(); ++r ) {
				for ( int c = 0; c < this.getCols(); ++c ) {
					buffer.append( bits[r][c] );
				}
			}

			return buffer.toString();
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		MainOriginal2 solver = new MainOriginal2();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
