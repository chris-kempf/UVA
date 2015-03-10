package com.kempf.uva182;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			String nextBond = data.nextToken();
			int charPosition = Integer.parseInt( data.nextToken() );
			calcNextTable( nextBond, charPosition );
		}
	}

	private void calcNextTable( String nextBond, int position ) {
          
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
