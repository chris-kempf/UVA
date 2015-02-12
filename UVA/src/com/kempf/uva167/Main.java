package com.kempf.uva167;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		EightQueensSolutionManager solutionManager = new EightQueensSolutionManager();
		String input = Main.readln();
		int boards = Integer.parseInt( input.trim() );

		for ( int i = 0; i < boards; ++i ) {
			scoreBoard( loadBoardValues(), solutionManager );
		}
	}

	private void scoreBoard( int[][] boardValues, EightQueensSolutionManager solutionManager ) {
		int highestScore = 0;

		for ( EightQueenSolution solution : solutionManager.getSolutions() ) {
			int score = 0;

			for ( BoardCoordinate coord : solution.getSolution() ) {
				score += boardValues[coord.getRow()][coord.getCol()];
			}

			if ( score > highestScore ) {
				highestScore = score;
			}
		}

		System.out.println( String.format( "%5d", highestScore ) );
	}

	private int[][] loadBoardValues() throws IOException {
		int[][] chessboard = new int[ 8 ][ 8 ];

		StringTokenizer toke = null;
		for ( int row = 0; row < 8; ++row ) {
			toke = new StringTokenizer( Main.readln() );

			for ( int col = 0; col < 8; ++col ) {
				chessboard[row][col] = Integer.parseInt( toke.nextToken() );
			}
		}

		return chessboard;
	}

	private static class EightQueensSolutionManager {
		private List<EightQueenSolution> solutions = new ArrayList<EightQueenSolution>();

		public EightQueensSolutionManager() {
			init();
		}

		public List<EightQueenSolution> getSolutions() {
			return solutions;
		}

		private void init() {
			PermutationGenerator generator = new DijkstrasPermutationGenerator( new int[] { 0, 1, 2, 3, 4, 5, 6, 7 } );

			while ( generator.hasNextPermutation() ) {
				checkPermutationForSolution( generator.nextPermutation() );
			}
		}

		private void checkPermutationForSolution( Permutation permutation ) {
			QueenConfig config = new QueenConfig( permutation.getPermIndices() );

			if ( config.isEightQueenSolution() ) {
				solutions.add( new EightQueenSolution( permutation.getPermIndices() ) );
			}
		}
	}

	private static class QueenConfig {
		private boolean[][] queens = new boolean[ 8 ][ 8 ];
		private int[] queensByColumn;

		public QueenConfig( int[] queensByColumn ) {
			this.queensByColumn = queensByColumn;
			init();
		}

		public boolean isEightQueenSolution() {
			for ( int colIdx = 0; colIdx < 8; ++colIdx ) {
				BoardCoordinate coord = new BoardCoordinate( queensByColumn[colIdx], colIdx );

				for ( int steps = 1; steps < 8; ++steps ) {
					for ( BoardCoordinate attackCoord : BoardDeltas.getCoordsForStep( coord, steps ) ) {
						if ( queens[attackCoord.getRow()][attackCoord.getCol()] ) {
							return false;
						}
					}
				}
			}

			return true;
		}

		private void init() {
			for ( int col = 0; col < queensByColumn.length; ++col ) {
				queens[queensByColumn[col]][col] = true;
			}
		}

		private static enum BoardDeltas {
			Up( -1, 0 ), UpLeft( -1, -1 ), Left( 0, -1 ), DownLeft( 1, -1 ), Down( 1, 0 ), DownRight( 1, 1 ), Right( 0, 1 ), UpRight( -1, 1 );

			public static List<BoardCoordinate> getCoordsForStep( BoardCoordinate current, int stepSize ) {
				List<BoardCoordinate> coords = new ArrayList<BoardCoordinate>();
				int curRow = current.getRow();
				int curCol = current.getCol();

				for ( BoardDeltas delta : BoardDeltas.values() ) {
					int nextRow = curRow + delta.deltaRow * stepSize;
					int nextCol = curCol + delta.deltaCol * stepSize;

					if ( nextRow >= 0 && nextRow <= 7 && nextCol >= 0 && nextCol <= 7 ) {
						coords.add( new BoardCoordinate( nextRow, nextCol ) );
					}
				}

				return coords;
			}

			private BoardDeltas( int deltaRow, int deltaCol ) {
				this.deltaRow = deltaRow;
				this.deltaCol = deltaCol;
			}

			private int deltaRow;
			private int deltaCol;
		}
	}

	private static class EightQueenSolution {
		private int[] columns = new int[ 8 ];
		private List<BoardCoordinate> solution;

		public EightQueenSolution( int[] columns ) {
			System.arraycopy( columns, 0, this.columns, 0, 8 );
		}

		public List<BoardCoordinate> getSolution() {
			if ( solution == null ) {
				loadSolution();
			}

			return solution;
		}

		private void loadSolution() {
			solution = new ArrayList<BoardCoordinate>();

			for ( int col = 0; col < 8; ++col ) {
				solution.add( new BoardCoordinate( columns[col], col ) );
			}
		}

	}

	private static class BoardCoordinate {
		private final int row;
		private final int col;

		public BoardCoordinate( int row, int col ) {
			this.row = row;
			this.col = col;
		}

		public int getRow() {
			return row;
		}

		public int getCol() {
			return col;
		}

	}

	private static class DijkstrasPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;

		public DijkstrasPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasNextPermutation() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public Permutation nextPermutation() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}

			return new Permutation( indices );
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
		}

	}

	private static class Permutation {
		private final int[] permIndices;

		public Permutation( int[] permIndices ) {
			this.permIndices = permIndices;
		}

		public int[] getPermIndices() {
			return permIndices;
		}

		@Override
		public String toString() {
			return "Permutation [permIndices=" + Arrays.toString( permIndices ) + "]";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( permIndices );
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
			Permutation other = (Permutation) obj;
			if ( !Arrays.equals( permIndices, other.permIndices ) )
				return false;
			return true;
		}

	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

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
