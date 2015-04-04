package com.kempf.uva10038;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final String JOLLY = "Jolly";
	private static final String NOT_JOLLY = "Not jolly";

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );
			int n = Integer.parseInt( data.nextToken() );

			if ( n == 1 ) {
				System.out.println( JOLLY );
				continue;
			}

			Set<Integer> js = new HashSet<Integer>();
			int last = Integer.parseInt( data.nextToken() );
			for ( int i = 1; i < n; ++i ) {
				int next = Integer.parseInt( data.nextToken() );

				js.add( Math.abs( last - next ) );
				last = next;
			}

			if ( js.size() != n - 1 ) {
				System.out.println( NOT_JOLLY );
				continue;
			}

			List<Integer> jsList = new ArrayList<Integer>( js );
			Collections.sort( jsList );
			if ( jsList.get( 0 ) == 1 && jsList.get( jsList.size() - 1 ) == n - 1 ) {
				System.out.println( JOLLY );
			} else {
				System.out.println( NOT_JOLLY );
			}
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
