package com.kempf.uva492;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class MainOriginal2 {
	private static final char[] PIG_VOWELS = "AEIOUaeiou".toCharArray();
	private static final String AY = "ay";

	void solve() throws IOException {
		String input;

		while ( ( input = MainOriginal2.readln() ) != null ) {
			System.out.println( pigify( input ) );
		}
	}

	private String pigify( String line ) {
		StringBuilder buffer = new StringBuilder( line.length() );
		int len = line.length();
		String word = "";
		char[] lets = line.toCharArray();

		for ( int i = 0; i < len; ++i ) {
			char cur = lets[i];

			if ( cur >= 'A' && cur <= 'Z' || cur >= 'a' && cur <= 'z' ) {
				word += lets[i];
			} else {
				if ( word.length() > 0 ) {
					buffer.append( pigWord( word ) );
					word = "";
				}

				buffer.append( lets[i] );
			}
		}

		if ( word.length() > 0 ) {
			buffer.append( pigWord( word ) );
		}

		return buffer.toString();
	}

	private String pigWord( String word ) {
		char first = word.charAt( 0 );

		for ( int i = 0; i < PIG_VOWELS.length; ++i ) {
			if ( first == PIG_VOWELS[i] ) {
				return word + AY;
			}
		}

		return word.substring( 1 ) + first + AY;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 * 3 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		MainOriginal2 solver = new MainOriginal2();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
