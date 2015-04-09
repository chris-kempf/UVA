package com.kempf.uva353;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();
			System.out.println( String.format( "The string '%s' contains %d palindromes.", input, pals( input ) ) );
		}
	}

	private int pals( String pal ) {
		Set<String> pals = new HashSet<String>();
		int len = pal.length();

		for ( int i = 0; i < len; ++i ) {
			for ( int j = 1; j <= len; ++j ) {
				if ( i + j <= len ) {
					String pos = pal.substring( i, i + j );
					int pLen = pos.length();
					boolean isPal = true;

					for ( int k = 0; k < pLen / 2; ++k ) {
						if ( pos.charAt( k ) != pos.charAt( pLen - k - 1 ) ) {
							isPal = false;
							break;
						}
					}

					if ( isPal ) {
						pals.add( pos );
					}
				}
			}
		}

		return pals.size();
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
