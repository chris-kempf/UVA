package com.kempf.uva10226;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Main {
	void solve() throws IOException {
		String input;
		Map<String, Integer> speciesToCount = new HashMap<String, Integer>();
		int count = 0;
		int cases = Integer.parseInt( Main.readln() );
		Main.readln();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			count = 0;
			while ( ( input = Main.readln() ) != null ) {
				input = input.trim();
				if ( input.isEmpty() ) {
					break;
				}

				Integer speciesCount = speciesToCount.get( input );
				if ( speciesCount == null ) {
					speciesCount = 0;
				}

				++speciesCount;
				speciesToCount.put( input, speciesCount );
				++count;
			}

			print( speciesToCount, count );
			speciesToCount.clear();
		}
	}

	private void print( Map<String, Integer> speciesToCount, long count ) {
		List<String> keys = new ArrayList<String>( speciesToCount.keySet() );
		Collections.sort( keys );

		for ( String tree : keys ) {
			double speciesCount = speciesToCount.get( tree );

			System.out.println( String.format( "%s %.4f", tree, speciesCount / count * 100 ) );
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
