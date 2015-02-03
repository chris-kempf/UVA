package com.kempf.uva103;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int numBoxes = Integer.parseInt( data.nextToken() );
			int boxDimensions = Integer.parseInt( data.nextToken() );

			List<HyperBox> boxes = loadBoxes( numBoxes, boxDimensions );
			Collections.sort( boxes );

			int[] longestRun = new int[ boxes.size() ];
			int[] previousLinks = new int[ boxes.size() ];
			previousLinks[0] = -1;
			longestRun[0] = 1;
			int longest = 1;
			int longestIdx = 0;

			for ( int i = 1; i < boxes.size(); ++i ) {
				HyperBox currentBox = boxes.get( i );
				int bestRunWithBox = 1;
				int previous = -1;

				for ( int j = i - 1; j >= 0; --j ) {
					if ( currentBox.nestsInside( boxes.get( j ) ) ) {
						int bestWithBoxJ = longestRun[j] + 1;

						if ( bestWithBoxJ > bestRunWithBox ) {
							bestRunWithBox = bestWithBoxJ;
							previous = j;
						}
					}
				}

				longestRun[i] = bestRunWithBox;
				previousLinks[i] = previous;
				if ( bestRunWithBox > longest ) {
					longest = bestRunWithBox;
					longestIdx = i;
				}
			}

			printSolution( longestRun, boxes, longestIdx, previousLinks );
		}
	}

	private void printSolution( int[] longestRun, List<HyperBox> boxes, int longestIdx, int[] previousLinks ) {
		int longest = longestRun[longestIdx];
		System.out.println( longest );
		StringBuilder buffer = new StringBuilder( 256 );

		int idx = longestIdx;
		while ( idx != -1 ) {
			buffer.append( boxes.get( idx ).boxId );
			idx = previousLinks[idx];

			if ( idx != -1 ) {
				buffer.append( ' ' );
			}
		}

		System.out.println( buffer.toString() );
	}

	private List<HyperBox> loadBoxes( int num, int dims ) {
		List<HyperBox> boxes = new ArrayList<HyperBox>( num );
		String box = null;

		for ( int i = 0; i < num; ++i ) {
			box = Main.readln( 512 );
			StringTokenizer data = new StringTokenizer( box );
			HyperBox hyperBox = new HyperBox( dims, i + 1 );

			for ( int dim = 0; dim < dims; ++dim ) {
				hyperBox.addDimension( Integer.parseInt( data.nextToken() ), dim );
			}

			hyperBox.sortByDimensionsLargestFirst();
			boxes.add( hyperBox );
		}

		return boxes;
	}

	private static class HyperBox implements Comparable<HyperBox> {
		private int[] dimensions;
		private int boxId;

		public HyperBox( int dims, int boxId ) {
			dimensions = new int[ dims ];
			this.boxId = boxId;
		}

		public void addDimension( int dim, int dimIdx ) {
			dimensions[dimIdx] = dim;
		}

		public void sortByDimensionsLargestFirst() {
			Arrays.sort( dimensions );
			reverse();
		}

		public boolean nestsInside( HyperBox other ) {
			for ( int i = 0; i < dimensions.length; ++i ) {
				if ( dimensions[i] >= other.dimensions[i] ) {
					return false;
				}
			}

			return true;
		}

		private void reverse() {
			int len = dimensions.length;

			for ( int i = 0; i < len / 2; ++i ) {
				int smallestUnreversed = dimensions[i];
				dimensions[i] = dimensions[len - 1 - i];
				dimensions[len - 1 - i] = smallestUnreversed;
			}
		}

		@Override
		public String toString() {
			return "HyperBox [dimensions=" + Arrays.toString( dimensions ) + ", boxId=" + boxId + "]";
		}

		@Override
		public int compareTo( HyperBox other ) {
			for ( int i = 0; i < dimensions.length; ++i ) {
				if ( dimensions[i] != other.dimensions[i] ) {
					return other.dimensions[i] - dimensions[i];
				}
			}

			return 0;
		}

	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
