package com.kempf.uva12356;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class MainOriginal {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = MainOriginal.readln() ) != null ) {
			data = new StringTokenizer( input );

			int soldiers = Integer.parseInt( data.nextToken() );
			int battleReports = Integer.parseInt( data.nextToken() );

			if ( soldiers == 0 && battleReports == 0 ) {
				break;
			}
			byte[] sArray = new byte[ soldiers + 1 ];

			for ( int bIdx = 0; bIdx < battleReports; ++bIdx ) {
				data = new StringTokenizer( MainOriginal.readln() );
				int left = Integer.parseInt( data.nextToken() );
				int right = Integer.parseInt( data.nextToken() );

				if ( left > right ) {
					int temp = left;
					left = right;
					right = temp;
				}
				
				for ( int killed = left; killed <= right; ++killed ) {
					sArray[killed] = 1;
				}

				int aliveLeft = aliveLeft( sArray, left );
				int aliveRight = aliveRight( sArray, right );

				String leftStr = aliveLeft == -1 ? "*" : String.valueOf( aliveLeft );
				String rightStr = aliveRight == -1 ? "*" : String.valueOf( aliveRight );

				System.out.println( leftStr + " " + rightStr );
			}

			System.out.println( '-' );
		}
	}

	private int aliveRight( byte[] sArray, int start ) {
		int aliveRight = start;

		while ( aliveRight < sArray.length ) {
			if ( sArray[aliveRight] == 0 ) {
				break;
			}

			++aliveRight;

			if ( aliveRight == sArray.length ) {
				return -1;
			}
		}

		return aliveRight;
	}

	private int aliveLeft( byte[] sArray, int start ) {
		int aliveLeft = start;

		while ( aliveLeft > 0 ) {
			if ( sArray[aliveLeft] == 0 ) {
				break;
			}

			--aliveLeft;

			if ( aliveLeft == 0 ) {
				return -1;
			}
		}

		return aliveLeft;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		MainOriginal solver = new MainOriginal();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
