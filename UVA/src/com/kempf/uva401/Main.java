package com.kempf.uva401;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

class Main {
	private static Map<Character, Character> charToRev;

	static {
		charToRev = new HashMap<Character, Character>();
		charToRev.put( 'A', 'A' );
		charToRev.put( 'E', '3' );
		charToRev.put( '3', 'E' );
		charToRev.put( 'H', 'H' );
		charToRev.put( 'I', 'I' );
		charToRev.put( 'J', 'L' );
		charToRev.put( 'L', 'J' );
		charToRev.put( 'M', 'M' );
		charToRev.put( 'O', 'O' );
		charToRev.put( 'S', '2' );
		charToRev.put( '2', 'S' );
		charToRev.put( 'T', 'T' );
		charToRev.put( 'U', 'U' );
		charToRev.put( 'V', 'V' );
		charToRev.put( 'W', 'W' );
		charToRev.put( 'X', 'X' );
		charToRev.put( 'Y', 'Y' );
		charToRev.put( 'Z', '5' );
		charToRev.put( '5', 'Z' );
		charToRev.put( '1', '1' );
		charToRev.put( '8', '8' );
	}

	void solve() throws IOException {
		String potentialPal;

		while ( ( potentialPal = readNextNonEmptyLine() ) != null ) {
			potentialPal = potentialPal.trim();

			boolean mirrored = isMirrored( potentialPal );
			boolean pal = isPal( potentialPal );

			if ( !mirrored && !pal ) {
				System.out.println( potentialPal + " -- is not a palindrome." );
			} else if ( pal && !mirrored ) {
				System.out.println( potentialPal + " -- is a regular palindrome." );
			} else if ( !pal && mirrored ) {
				System.out.println( potentialPal + " -- is a mirrored string." );
			} else {
				System.out.println( potentialPal + " -- is a mirrored palindrome." );
			}

			System.out.println();
		}
	}

	private boolean isMirrored( String str ) {
		StringBuilder buffer = new StringBuilder( str.length() );
		buffer.append( str );

		for ( int i = 0, limit = str.length(); i < limit; ++i ) {
			char cur = str.charAt( i );

			if ( charToRev.containsKey( cur ) ) {
				buffer.setCharAt( i, charToRev.get( cur ) );
			} else {
				return false;
			}
		}

		return str.equals( rev( buffer.toString() ) );
	}

	private String rev( String str ) {
		char[] reved = new char[ str.length() ];
		int len = str.length();

		for ( int i = 0; i < len; ++i ) {
			reved[len - i - 1] = str.charAt( i );
			reved[i] = str.charAt( len - i - 1 );
		}

		return new String( reved );
	}

	private boolean isPal( String str ) {
		int len = str.length();

		for ( int i = 0; i < len; ++i ) {
			if ( str.charAt( i ) != str.charAt( len - i - 1 ) ) {
				return false;
			}
		}

		return true;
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
