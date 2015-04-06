package com.kempf.uva10264;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
	private static int[] POWS;

	static {
		POWS = new int[ 15 ];
		POWS[0] = 1;

		for ( int i = 1; i < POWS.length; ++i ) {
			POWS[i] = POWS[i - 1] * 2;
		}
	}

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int N = Integer.parseInt( input.trim() );
			int numCorners = (int) Math.pow( 2, N );
			int[] weights = new int[ numCorners ];

			for ( int i = 0; i < numCorners; ++i ) {
				weights[i] = Integer.parseInt( Main.readln().trim() );
			}

			int[] potencies = new int[ numCorners ];
			for ( int e = 0; e < numCorners; ++e ) {
				int pe = 0;

				for ( int j = 0; j < N; ++j ) {
					if ( ( e & POWS[j] ) == 0 ) {
						pe += weights[e + POWS[j]];
					} else {
						pe += weights[e - POWS[j]];
					}
				}

				potencies[e] = pe;
			}

			int max = 0;
			for ( int e = 0; e < numCorners; ++e ) {
				for ( int j = 0; j < N; ++j ) {
					if ( ( e & POWS[j] ) == 0 ) {
						int cur = potencies[e] + potencies[e + POWS[j]];

						if ( cur > max ) {
							max = cur;
						}
					} else {
						int cur = potencies[e] + potencies[e - POWS[j]];

						if ( cur > max ) {
							max = cur;
						}
					}
				}
			}

			System.out.println( max );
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
