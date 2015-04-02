package com.kempf.uva12085;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {

	void solve() throws IOException {
		int serial = 1;
		while ( true ) {
			int nums = Integer.parseInt( Main.readln().trim() );

			if ( nums == 0 ) {
				break;
			}

			System.out.println( String.format( "Case %d:", serial ) );
			long startOfRange = Long.parseLong( Main.readln().trim() );
			long lastInRange = startOfRange;

			for ( int j = 1; j < nums; ++j ) {
				long next = Long.parseLong( Main.readln().trim() );

				if ( next - lastInRange != 1 ) {
					System.out.println( getRangeString( startOfRange, lastInRange ) );
					startOfRange = next;
				}

				lastInRange = next;
			}

			System.out.println( getRangeString( startOfRange, lastInRange ) );
			System.out.println();
			++serial;
		}
	}

	private String getRangeString( long start, long end ) {
		if ( start == end ) {
			return '0' + String.valueOf( start );
		}

		String startStr = '0' + String.valueOf( start );
		String endStr = '0' + String.valueOf( end );

		int leftMostDif = -1;
		for ( int idx = startStr.length() - 1; idx >= 0; --idx ) {
			if ( startStr.charAt( idx ) != endStr.charAt( idx ) ) {
				leftMostDif = idx;
			}
		}

		StringBuilder buffer = new StringBuilder( 32 );
		buffer.append( startStr ).append( '-' ).append( endStr.substring( leftMostDif ) );

		return buffer.toString();
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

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
