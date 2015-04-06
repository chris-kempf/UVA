package com.kempf.uva11988;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;

class Main {
	private static final char HOME = '[';
	private static final char END = ']';

	void solve() throws IOException {
		String input;
		StringBuilder buffer = new StringBuilder( 65536 );

		while ( ( input = Main.readln() ) != null ) {
			buffer.setLength( 0 );
			LinkedList<String> beiju = new LinkedList<String>();
			boolean appendToEnd = true;

			for ( char c : input.toCharArray() ) {
				switch ( c ) {
					case HOME :
						append( beiju, buffer, appendToEnd );
						appendToEnd = false;
						break;
					case END :
						append( beiju, buffer, appendToEnd );
						appendToEnd = true;
						break;
					default:
						buffer.append( c );
				}
			}

			append( beiju, buffer, appendToEnd );
			
			buffer.setLength( 0 );
			for ( String s : beiju ) {
				buffer.append( s );
			}

			System.out.println( buffer.toString() );
		}
	}

	private void append( LinkedList<String> beiju, StringBuilder buffer, boolean appendToEnd ) {
		if ( buffer.length() > 0 ) {
			if ( appendToEnd ) {
				beiju.addLast( buffer.toString() );
			} else {
				beiju.addFirst( buffer.toString() );
			}

			buffer.setLength( 0 );
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 * 2 );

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
