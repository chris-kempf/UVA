package com.kempf.uva11727;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;
		int N = Integer.parseInt( readNextNonEmptyLine() );

		for ( int caseNum = 1; caseNum <= N; ++caseNum ) {
			data = new StringTokenizer( readNextNonEmptyLine() );
			int[] sals = new int[] { Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) };
			Arrays.sort( sals );
			System.out.println( String.format( "Case %d: %d", caseNum, sals[1] ) );
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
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
