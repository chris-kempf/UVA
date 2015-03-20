package com.kempf.uva165;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			int stampsPerEnvelope = Integer.parseInt( data.nextToken() );
			int numStampDenoms = Integer.parseInt( data.nextToken() );

			if ( stampsPerEnvelope == 0 && numStampDenoms == 0 ) {
				break;
			}
		}
	}

	private void calcDenoms( int stampsPerEnvelope, int numStampDenoms ) {

	}

	
	
	private static final class Stamps {
		private List<Integer> stamps = new ArrayList<Integer>();
		private int max;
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
