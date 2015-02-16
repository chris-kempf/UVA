package com.kempf.uva152;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		int idx = 0;
		List<Tree> trees = new ArrayList<Tree>();
		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			int x = Integer.parseInt( data.nextToken() );
			int y = Integer.parseInt( data.nextToken() );
			int z = Integer.parseInt( data.nextToken() );

			if ( x == 0 && y == 0 && z == 0 ) {
				break;
			}

			trees.add( new Tree( idx++, x, y, z ) );
		}

		calcNeighbors( trees );
	}

	private void calcNeighbors( List<Tree> trees ) {
		int numTrees = trees.size();
		int[] neighborCount = new int[ 10 ];

		for ( int i = 0; i < numTrees; ++i ) {
			double closest = Double.MAX_VALUE;
			Tree iTree = trees.get( i );

			for ( int j = 0; j < numTrees; ++j ) {
				if ( i != j ) {
					double dist = iTree.distBetween( trees.get( j ) );

					if ( dist < closest ) {
						closest = dist;
					}
				}
			}

			if ( closest < 10.0 ) {
				++neighborCount[(int) closest];
			}
		}

		for ( int i = 0; i < neighborCount.length; ++i ) {
			System.out.print( String.format( "%4d", neighborCount[i] ) );
		}

		System.out.println();
	}

	private static class Tree {
		private int id;
		private int x;
		private int y;
		private int z;

		public Tree( int id, int x, int y, int z ) {
			this.id = id;
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public double distBetween( Tree other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) + ( z - other.z ) * ( z - other.z ) );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + id;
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
			Tree other = (Tree) obj;
			if ( id != other.id )
				return false;
			return true;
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
