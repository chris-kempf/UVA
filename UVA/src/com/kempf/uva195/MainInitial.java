package com.kempf.uva195;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class MainInitial {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = MainInitial.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int numWords = Integer.parseInt( data.nextToken() );

			for ( int i = 0; i < numWords; ++i ) {
				input = MainInitial.readln( 255 );
				data = new StringTokenizer( input );

				Set<String> words = new HashSet<String>();
				permute( "", data.nextToken(), words, new HashSet<RecursivePermutationCall>() );

				List<String> wordList = new ArrayList<String>( words );
				Collections.sort( wordList );

				for ( String word : wordList ) {
					System.out.println( word );
				}
			}
		}
	}
	
	private void permute( String prefix, String remainingLetters, Set<String> perms, Set<RecursivePermutationCall> callsSoFar ) {
		int n = remainingLetters.length();

		if ( n == 0 ) {
			perms.add( prefix );
		} else {
			RecursivePermutationCall call = new RecursivePermutationCall( null, null );
			for ( int i = 0; i < n; i++ ) {
				String newPrefix = prefix + remainingLetters.charAt( i );
				String remaining = remainingLetters.substring( 0, i ) + remainingLetters.substring( i + 1, n );

				call.setPrefix( newPrefix );
				call.setRemaining( remaining );

				if ( !callsSoFar.contains( call ) ) {
					callsSoFar.add( new RecursivePermutationCall( newPrefix, remaining ) );
					permute( newPrefix, remaining, perms, callsSoFar );
				}
			}
		}
	}

	private static class RecursivePermutationCall {
		private String prefix;
		private String remaining;

		public RecursivePermutationCall( String prefix, String remaining ) {
			this.prefix = prefix;
			this.remaining = remaining;
		}

		public void setPrefix( String prefix ) {
			this.prefix = prefix;
		}

		public void setRemaining( String remaining ) {
			this.remaining = remaining;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( prefix == null ) ? 0 : prefix.hashCode() );
			result = prime * result + ( ( remaining == null ) ? 0 : remaining.hashCode() );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			RecursivePermutationCall other = (RecursivePermutationCall) obj;
			if ( prefix == null ) {
				if ( other.prefix != null )
					return false;
			} else if ( !prefix.equals( other.prefix ) )
				return false;
			if ( remaining == null ) {
				if ( other.remaining != null )
					return false;
			} else if ( !remaining.equals( other.remaining ) )
				return false;
			return true;
		}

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
		MainInitial myWork = new MainInitial();
		myWork.solve();
	}

}
