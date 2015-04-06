package com.kempf.uva12356;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int LEFT_IDX = 0;
	private static final int RIGHT_IDX = 1;

	private static final int[] EMPTY = new int[ 100001 ];

	void solve() throws IOException {
		int[][] sArray = new int[ 2 ][ 100001 ];
		String input = null;
		StringTokenizer tokenizer;

		while ( ( input = Main.readln() ) != null ) {
			String[] nextCase = input.trim().split( " " );
			int soldiers = Integer.parseInt( nextCase[0] );
			int battleReports = Integer.parseInt( nextCase[1] );

			if ( soldiers == 0 && battleReports == 0 ) {
				break;
			}

			System.arraycopy( EMPTY, 0, sArray[LEFT_IDX], 0, soldiers + 1 );
			System.arraycopy( EMPTY, 0, sArray[RIGHT_IDX], 0, soldiers + 1 );

			StringBuilder buffer = new StringBuilder( 1024 );
			for ( int bIdx = 0; bIdx < battleReports; ++bIdx ) {
				tokenizer = new StringTokenizer( Main.readln() );
				int left = Integer.parseInt( tokenizer.nextToken() );
				int right = Integer.parseInt( tokenizer.nextToken() );

				if ( left > right ) {
					int temp = left;
					left = right;
					right = temp;
				}

				if ( left - 1 == 0 ) {
					sArray[LEFT_IDX][right] = -1;
				} else {
					sArray[LEFT_IDX][right] = left - 1;
				}

				sArray[RIGHT_IDX][left] = right + 1;

				int aliveLeft = aliveLeft( sArray, right );
				int aliveRight = aliveRight( sArray, left, soldiers );

				String leftStr = aliveLeft == -1 ? "*" : String.valueOf( aliveLeft );
				String rightStr = aliveRight == -1 ? "*" : String.valueOf( aliveRight );

				buffer.append( leftStr ).append( " " ).append( rightStr ).append( '\n' );
			}

			buffer.append( '-' ).append( '\n' );
			System.out.print( buffer.toString() );
		}
	}

	private int aliveRight( int[][] sArray, int start, int soldiers ) {
		int aliveRight = start;
		Set<Integer> indices = new HashSet<Integer>();
		indices.add( start );

		while ( aliveRight < sArray[RIGHT_IDX].length ) {
			if ( sArray[RIGHT_IDX][aliveRight] == -1 ) {
				aliveRight = -1;
			}

			if ( sArray[RIGHT_IDX][aliveRight] == 0 ) {
				break;
			}

			aliveRight = sArray[RIGHT_IDX][aliveRight];

			if ( aliveRight <= soldiers ) {
				indices.add( aliveRight );
			}

			if ( aliveRight > soldiers ) {
				aliveRight = -1;
				break;
			}
		}

		fillInVals( sArray[RIGHT_IDX], aliveRight, indices );
		return aliveRight;
	}

	private int aliveLeft( int[][] sArray, int start ) {
		int aliveLeft = start;
		Set<Integer> indices = new HashSet<Integer>();
		indices.add( start );

		while ( aliveLeft > 0 ) {
			if ( sArray[LEFT_IDX][aliveLeft] == -1 ) {
				aliveLeft = -1;
				break;
			}

			if ( sArray[LEFT_IDX][aliveLeft] == 0 ) {
				break;
			}

			if ( aliveLeft != -1 ) {
				aliveLeft = sArray[LEFT_IDX][aliveLeft];
			}

			if ( aliveLeft != -1 ) {
				indices.add( aliveLeft );
			}
		}

		fillInVals( sArray[LEFT_IDX], aliveLeft, indices );
		return aliveLeft;
	}

	private void fillInVals( int[] sArray, int val, Set<Integer> indices ) {
		for ( int idx : indices ) {
			sArray[idx] = val;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 256 );

	static String readln() throws IOException {
		return br.readLine();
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
