package com.kempf.uva10346;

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

			int n = Integer.parseInt( data.nextToken() );
			int k = Integer.parseInt( data.nextToken() );
			System.out.println( numSmokes( n, k, 0 ) );
		}
	}

	private int numSmokes( int n, int k, int loneButts ) {
		int smoked = n;

		while ( n >= k ) {
			smoked += n / k;
			n = n / k + n % k;
		}

		return smoked;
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
