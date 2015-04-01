package com.kempf.uva454;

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
		int testCases = Integer.parseInt( Main.readln().trim() );
		Main.readln();

		String next = null;
		List<PossibleAnagram> possibleAnagrams = new ArrayList<PossibleAnagram>();
		for ( int i = 0; i < testCases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			while ( true ) {
				if ( ( next = Main.readln() ) == null ) {
					break;
				}

				if ( next.trim().isEmpty() ) {
					break;
				}

				possibleAnagrams.add( new PossibleAnagram( next ) );
			}

			findAnagrams( possibleAnagrams );
			possibleAnagrams.clear();
		}
	}

	private void findAnagrams( List<PossibleAnagram> possibleAnagrams ) {
		List<AnagramPair> pairs = new ArrayList<AnagramPair>();

		for ( int i = 0; i < possibleAnagrams.size(); ++i ) {
			for ( int j = i + 1; j < possibleAnagrams.size(); ++j ) {
				if ( possibleAnagrams.get( i ).equals( possibleAnagrams.get( j ) ) ) {
					pairs.add( new AnagramPair( possibleAnagrams.get( i ).anagram, possibleAnagrams.get( j ).anagram ) );
				}
			}
		}

		Collections.sort( pairs );

		for ( AnagramPair pair : pairs ) {
			System.out.println( pair.one + " = " + pair.two );
		}
	}

	private static class AnagramPair implements Comparable<AnagramPair> {
		private String one;
		private String two;

		public AnagramPair( String one, String two ) {
			this.one = one;
			this.two = two;

			if ( two.compareTo( one ) < 0 ) {
				this.two = one;
				this.one = two;
			}
		}

		@Override
		public int compareTo( AnagramPair o ) {
			int dFirst = one.compareTo( o.one );

			if ( dFirst != 0 ) {
				return dFirst;
			}

			return two.compareTo( o.two );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( one == null ) ? 0 : one.hashCode() );
			result = prime * result + ( ( two == null ) ? 0 : two.hashCode() );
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
			AnagramPair other = (AnagramPair) obj;
			if ( one == null ) {
				if ( other.one != null )
					return false;
			} else if ( !one.equals( other.one ) )
				return false;
			if ( two == null ) {
				if ( other.two != null )
					return false;
			} else if ( !two.equals( other.two ) )
				return false;
			return true;
		}

	}

	private static class PossibleAnagram {
		private String anagram;
		private Map<Character, Integer> count = new HashMap<Character, Integer>();

		public PossibleAnagram( String pal ) {
			this.anagram = pal;

			for ( char c : pal.toCharArray() ) {
				if ( c == ' ' ) {
					continue;
				}

				Integer cur = count.get( c );

				if ( cur == null ) {
					cur = 0;
				}

				++cur;
				count.put( c, cur );
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( count == null ) ? 0 : count.hashCode() );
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
			PossibleAnagram other = (PossibleAnagram) obj;
			if ( count == null ) {
				if ( other.count != null )
					return false;
			} else if ( !count.equals( other.count ) )
				return false;
			return true;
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
