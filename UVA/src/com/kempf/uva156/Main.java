package com.kempf.uva156;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		List<String> words = new ArrayList<String>();
		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );
			while ( data.hasMoreTokens() ) {
				words.add( data.nextToken() );
			}
		}

		findRelativeAnagrams( words );
	}

	private void findRelativeAnagrams( List<String> words ) {
		List<String> ananagrams = new ArrayList<String>();

		for ( int i = 0; i < words.size(); ++i ) {
			String word = words.get( i );
			String sortedLowerCase = getLowerCaseSorted( word );
			Set<String> allButWord = getSortedLowerCase( words, i );

			if ( !allButWord.contains( sortedLowerCase ) ) {
				ananagrams.add( word );
			}
		}

		Collections.sort( ananagrams );
		for ( String ananagram : ananagrams ) {
			System.out.println( ananagram );
		}
	}

	private String getLowerCaseSorted( String word ) {
		char[] chars = word.toLowerCase().toCharArray();
		Arrays.sort( chars );
		return new String( chars );
	}

	private Set<String> getSortedLowerCase( List<String> words, int ignoreIdx ) {
		Set<String> lower = new HashSet<String>();

		for ( int i = 0; i < words.size(); ++i ) {
			if ( i != ignoreIdx ) {
				String word = words.get( i );
				lower.add( getLowerCaseSorted( word ) );
			}
		}

		return lower;
	}

	protected int readInt() {
		String input = Main.readln( 32 );
		StringTokenizer data = new StringTokenizer( input );
		return Integer.parseInt( data.nextToken() );
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
