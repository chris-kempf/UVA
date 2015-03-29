package com.kempf.uva573;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			int height = Integer.parseInt( data.nextToken() );

			if ( height == 0 ) {
				break;
			}

			int climbDist = Integer.parseInt( data.nextToken() );
			int slideDist = Integer.parseInt( data.nextToken() );
			int fatigueFactor = Integer.parseInt( data.nextToken() );

			snailResults( height, climbDist, slideDist, fatigueFactor );
		}
	}

	private void snailResults( double height, double climbDist, double slideDist, double fatigueFactor ) {
		double loc = 0.0;
		fatigueFactor /= 100.0;
		double fatigueLoss = climbDist * fatigueFactor;
		double climb = climbDist;

		for ( int day = 1;; ++day ) {
			loc += climb;

			if ( loc > height ) {
				System.out.println( "success on day " + day );
				return;
			}

			loc -= slideDist;
			if ( loc < 0.0 ) {
				System.out.println( "failure on day " + day );
				return;
			}

			climb -= fatigueLoss;
			if ( climb < 0.0 ) {
				climb = 0.0;
			}
		}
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
