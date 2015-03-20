package com.kempf.uva176;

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

		}
	}

	private static enum SideOfOddAddresses {
		Right, Left
	}

	private static enum Direction {
		North( SideOfOddAddresses.Left ), South( SideOfOddAddresses.Right ), East( SideOfOddAddresses.Right ), West( SideOfOddAddresses.Left );

		private SideOfOddAddresses oddSide;

		private Direction( SideOfOddAddresses oddSide ) {
			this.oddSide = oddSide;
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
