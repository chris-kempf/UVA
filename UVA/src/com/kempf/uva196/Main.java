package com.kempf.uva196;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input = readNextNonEmptyLine();
		StringTokenizer data;

		int numSheets = Integer.parseInt( input.trim() );
		for ( int i = 0; i < numSheets; ++i ) {
			input = readNextNonEmptyLine();
			data = new StringTokenizer( input );

			int cols = Integer.parseInt( data.nextToken() );
			int rows = Integer.parseInt( data.nextToken() );
			Spreadsheet sheet = new Spreadsheet( cols, rows );

			for ( int r = 1; r <= rows; ++r ) {
				String nextEmptyLine = readNextNonEmptyLine();
				data = new StringTokenizer( nextEmptyLine );

				for ( int c = 1; c <= cols; ++c ) {
					int id = ( r - 1 ) * cols + c - 1;
					sheet.addCell( CellFactory.loadCell( data.nextToken(), id, cols ), r, c, id );
				}
			}

			sheet.calcSheet();
			printSheet( sheet );
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private void printSheet( Spreadsheet sheet ) {
		for ( int row = 1; row < sheet.getRowCount(); ++row ) {
			for ( int col = 1; col < sheet.getColumnCount(); ++col ) {
				System.out.print( sheet.sheet[row][col].getValue() );

				if ( col < sheet.getColumnCount() - 1 ) {
					System.out.print( " " );
				}
			}

			System.out.println();
		}
	}

	private static class Spreadsheet {
		private Cell[][] sheet;
		private Map<Integer, CellCoordinate> idToCoordinate = new HashMap<Integer, CellCoordinate>();
		private int[] calcOrder;

		public Spreadsheet( int col, int row ) {
			sheet = new Cell[ row + 1 ][ col + 1 ];
		}

		public void addCell( Cell cell, int row, int col, int id ) {
			sheet[row][col] = cell;
			idToCoordinate.put( id, new CellCoordinate( row, col, id ) );
		}

		public int getCellValue( CellCoordinate coord ) {
			return getCellForCoordinate( coord ).getValue();
		}

		public void calcSheet() {
			computeCalcOrder();

			for ( int calcOrderIdx = 0; calcOrderIdx < calcOrder.length; ++calcOrderIdx ) {
				int vertexToCalc = calcOrder[calcOrderIdx];
				getCellForIdx( vertexToCalc ).calc( this );
			}
		}

		public int getRowCount() {
			return sheet.length;
		}

		public int getColumnCount() {
			return sheet[0].length;
		}

		private Vertex getCellAsVertex( int id ) {
			return (Vertex) getCellForIdx( id );
		}

		private Cell getCellForIdx( int idx ) {
			CellCoordinate coord = idToCoordinate.get( idx );

			if ( coord != null ) {
				return getCellForCoordinate( coord );
			}

			return null;
		}

		private Cell getCellForCoordinate( CellCoordinate coord ) {
			return sheet[coord.row][coord.column];
		}

		private int getNumCells() {
			return ( sheet.length - 1 ) * ( sheet[0].length - 1 );
		}

		private void computeCalcOrder() {
			int numCells = getNumCells();
			calcOrder = new int[ numCells ];
			boolean[] visited = new boolean[ numCells ];
			int currentCellIdx = 0;
			Stack<Vertex> dfsStack = new Stack<Vertex>();

			for ( int cellVertexIdx = 0; cellVertexIdx < numCells; ++cellVertexIdx ) {
				if ( !visited[cellVertexIdx] ) {
					Vertex start = getCellAsVertex( cellVertexIdx );
					dfsStack.push( start );

					while ( !dfsStack.isEmpty() ) {
						Vertex vertex = dfsStack.pop();

						boolean pushedOne = false;
						for ( Integer vertIdx : vertex.getIncidentVertices() ) {
							if ( !visited[vertIdx] ) {
								dfsStack.push( vertex );
								dfsStack.push( getCellAsVertex( vertIdx ) );
								pushedOne = true;
								break;
							}
						}

						if ( !pushedOne ) {
							visited[vertex.getId()] = true;
							calcOrder[currentCellIdx++] = vertex.getId();
						}
					}
				}
			}
		}
	}

	private static interface Vertex {

		public int getId();

		public List<Integer> getIncidentVertices();

	}

	private static class CellFactory {

		public static Cell loadCell( String cellContent, int id, int cols ) {
			if ( cellContent.startsWith( "=" ) ) {
				cellContent = cellContent.substring( 1 );

				String[] cellNames = cellContent.split( "\\+" );
				FormulaCell formula = new FormulaCell( id );
				for ( String sheetCoord : cellNames ) {
					formula.addDependentCellCoord( CellCoordinate.fromSheetCoord( sheetCoord, cols ) );
				}

				return formula;
			} else {
				return new ValueCell( Integer.parseInt( cellContent ), id );
			}
		}
	}

	private static class FormulaCell implements Cell, Vertex {
		private List<CellCoordinate> dependencies = new ArrayList<CellCoordinate>();
		private List<Integer> incidentVertices;
		private int value;
		private int id;

		public FormulaCell( int id ) {
			this.id = id;
		}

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

		@Override
		public int getId() {
			return id;
		}

		@Override
		public List<Integer> getIncidentVertices() {
			if ( incidentVertices == null ) {
				incidentVertices = new ArrayList<Integer>();

				for ( CellCoordinate coord : dependencies ) {
					incidentVertices.add( coord.id );
				}
			}

			return incidentVertices;
		}

	}

	private static class ValueCell implements Cell, Vertex {
		private int value;
		private int id;

		public ValueCell( int value, int id ) {
			this.value = value;
			this.id = id;
		}

		@Override
		public int getValue() {
			return value;
		}

		@Override
		public void calc( Spreadsheet sheet ) {
			// no need to do anything
		}

		@Override
		public int getId() {
			return id;
		}

		@Override
		public List<Integer> getIncidentVertices() {
			return Collections.emptyList();
		}

	}

	private static interface Cell {

		public int getValue();

		public void calc( Spreadsheet sheet );

	}

	private static class CellCoordinate {
		private final int row;
		private final int column;
		private int id;

		public static CellCoordinate fromSheetCoord( String sheetCoord, int cols ) {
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

			int row = Integer.parseInt( sheetCoord.substring( splitIdx ) );
			int id = ( row - 1 ) * cols + col - 1;
			return new CellCoordinate( row, col, id );
		}

		public CellCoordinate( int row, int column, int id ) {
			this.row = row;
			this.column = column;
			this.id = id;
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
