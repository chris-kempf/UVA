package com.kempf.uva10114;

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
			int duration = Integer.parseInt( data.nextToken() );

			if ( duration < 0 ) {
				break;
			}

			double payment = Double.parseDouble( data.nextToken() );
			double principal = Double.parseDouble( data.nextToken() );
			int depreciationRecords = Integer.parseInt( data.nextToken() );

			double[] dep = new double[ duration ];
			for ( int i = 0; i < depreciationRecords; ++i ) {
				data = new StringTokenizer( Main.readln() );

				int idx = Integer.parseInt( data.nextToken() );
				dep[idx] = Double.parseDouble( data.nextToken() );
			}

			processLoan( duration, payment, principal, dep );
		}
	}

	private void processLoan( int duration, double payment, double principal, double[] deps ) {
		principal -= payment;
		double carValue = principal - principal * deps[0];
		double depRate = deps[0];

		for ( int i = 1; i <= duration; ++i ) {
			principal -= payment;

			if ( i < deps.length && deps[i] > 0.0 ) {
				depRate = deps[i];
			}

			carValue -= carValue * depRate;

			if ( carValue > principal ) {
				System.out.println( i );
				return;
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
