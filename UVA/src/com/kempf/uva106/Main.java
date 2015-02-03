package com.kempf.uva106;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			StringTokenizer data = new StringTokenizer( input );
			calcTriples( Integer.parseInt( data.nextToken() ) );
		}
	}

	private void calcTriples( int num ) {
		int[] tripleElements = new int[ num + 1 ];
		Set<Triple> triples = new HashSet<Triple>();

		int limit = (int) Math.sqrt( num );
		for ( int s = 1; s <= limit; ++s ) {
			int ssq = s * s;

			for ( int r = s + 1; r <= limit; ++r ) {
				int rsq = r * r;
				Triple triple = new Triple( rsq - ssq, 2 * r * s, rsq + ssq );

				if ( triples.contains( triple ) ) {
					continue;
				}
				
				if ( triple.isRelativelyPrime() && triple.c <= num ) {
					for ( int a = 1, subLimit = num / triple.c; a <= subLimit; ++a ) {
						tripleElements[a * triple.a] = 1;
						tripleElements[a * triple.b] = 1;
						tripleElements[a * triple.c] = 1;
					}

					triples.add( triple );
				}
			}
		}

		int noTripleMember = 0;
		for ( int i = 1; i <= num; ++i ) {
			if ( tripleElements[i] == 0 ) {
				++noTripleMember;
			}
		}

		System.out.println( triples.size() + " " + noTripleMember );
	}

	private static class Triple implements Comparable<Triple> {
		private int a;
		private int b;
		private int c;

		public Triple( int a, int b, int c ) {
			this.a = a;
			this.b = b;
			this.c = c;
		}

		public boolean isRelativelyPrime() {
			return gcd( a, b ) == 1 && gcd( b, c ) == 1;
		}

		private int gcd( int a, int b ) {
			while ( b != 0 ) {
				int temp = b;
				b = a % b;
				a = temp;
			}

			return a;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + a;
			result = prime * result + b;
			result = prime * result + c;
			return result;
		}

		@Override
		public String toString() {
			return "Triple [a=" + a + ", b=" + b + ", c=" + c + "]";
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Triple other = (Triple) obj;
			if ( a != other.a )
				return false;
			if ( b != other.b )
				return false;
			if ( c != other.c )
				return false;
			return true;
		}

		@Override
		public int compareTo( Triple other ) {
			return a - other.a;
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
		Main myWork = new Main();
		myWork.solve();
	}

}
