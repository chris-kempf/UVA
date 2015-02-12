package com.kempf.uva196;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input = Main.readln();
		StringTokenizer data;

		int numSheets = Integer.parseInt( input.trim() );
		for ( int i = 0; i < numSheets; ++i ) {
			data = new StringTokenizer( input );

			int cols = Integer.parseInt( data.nextToken() );
			int rows = Integer.parseInt( data.nextToken() );
			Spreadsheet sheet = new Spreadsheet( cols, rows );

			System.out.println( CellCoordinate.fromSheetCoord( data.nextToken() ) );
		}
	}

	private static class Spreadsheet {
		private Cell[][] sheet;

		public Spreadsheet( int col, int row ) {
			sheet = new Cell[ row + 1 ][ col + 1 ];
		}

		public int getCellValue( CellCoordinate coord ) {
			return sheet[coord.row][coord.column].getValue();
		}

	}

	private static class CellFactory {

		public static Cell loadCell( String cellContent ) {
			if ( cellContent.startsWith( "=" ) ) {
				cellContent = cellContent.substring( 1 );

				String[] cellNames = cellContent.split( "\\+" );
				FormulaCell formula = new FormulaCell();
				for ( String sheetCoord : cellNames ) {
					formula.addDependentCellCoord( CellCoordinate.fromSheetCoord( sheetCoord ) );
				}

				return formula;
			} else {
				return new ValueCell( Integer.parseInt( cellContent ) );
			}
		}
	}

	private static class FormulaCell implements Cell {
		private List<CellCoordinate> dependencies = new ArrayList<CellCoordinate>();
		private int value;

		public void addDependentCellCoord( CellCoordinate cellCoord ) {
			dependencies.add( cellCoord );
		}

		@Override
		public int getValue() {
			return value;
		}

		@Override
		public void calc( Spreadsheet sheet ) {
			for ( CellCoordinate coord : dependencies ) {
				value += sheet.getCellValue( coord );
			}
		}

	}

	private static class ValueCell implements Cell {
		private int value;

		public ValueCell( int value ) {
			this.value = value;
		}

		@Override
		public int getValue() {
			return value;
		}

		@Override
		public void calc( Spreadsheet sheet ) {
			// no need to do anything
		}

	}

	private static interface Cell {

		public int getValue();

		public void calc( Spreadsheet sheet );

	}

	private static class CellCoordinate {
		private final int row;
		private final int column;

		public static CellCoordinate fromSheetCoord( String sheetCoord ) {
			int splitIdx = 1;

			while ( Character.isAlphabetic( sheetCoord.charAt( splitIdx ) ) ) {
				++splitIdx;
			}

			int col = 0;
			int multiplier = 1;
			String colDescriptor = sheetCoord.substring( 0, splitIdx );
			for ( int i = colDescriptor.length() - 1; i >= 0; --i ) {
				int curValue = colDescriptor.charAt( i ) - 'A' + 1;
				col += curValue * multiplier;
				multiplier *= 26;
			}

			return new CellCoordinate( col, Integer.parseInt( sheetCoord.substring( splitIdx ) ) );
		}

		public CellCoordinate( int row, int column ) {
			this.row = row;
			this.column = column;
		}

		@Override
		public String toString() {
			return "CellCoordinate [row=" + row + ", column=" + column + "]";
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
