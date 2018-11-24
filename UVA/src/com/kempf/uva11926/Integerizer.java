package com.kempf.uva11926;

import java.util.StringTokenizer;

/**
 * @author anacharsis 
 * born on - Apr 7, 2015
 */

public class Integerizer {
	private static final String TEST[] = new String[] { "5678 234 1 937 2028 22 837 023", "5678 234 1 937 2028 22 837 023" };

	public void integerize3( String intStr, int[] intAr, StringBuilder buffer ) {
		buffer.setLength( 0 );
		int idx = 0;
		int len = intStr.length();

		for ( int i = 0; i < len; ++i ) {
			if ( Character.isDigit( intStr.charAt( i ) ) ) {
				buffer.append( intStr.charAt( i ) );
			} else {
				intAr[idx++] = Integer.parseInt( buffer.toString() );
				buffer.setLength( 0 );
			}
		}

		if ( buffer.length() > 0 ) {
			intAr[idx] = Integer.parseInt( buffer.toString() );
		}
	}

	public void integerize( String intStr, int[] intAr, StringBuilder buffer ) {
		buffer.setLength( 0 );
		int idx = 0;
		int len = intStr.length();

		for ( int i = 0; i < len; ++i ) {
			int delta = intStr.charAt( i ) - '0';

			if ( delta >= 0 && delta <= 9 ) {
				buffer.append( (char) ( delta + '0' ) );
			} else {
				intAr[idx++] = Integer.parseInt( buffer.toString() );
				buffer.setLength( 0 );
			}
		}

		if ( buffer.length() > 0 ) {
			intAr[idx] = Integer.parseInt( buffer.toString() );
		}
	}

	public void integerize2( int[] inty ) {
		for ( String s : TEST ) {
			int idx = 0;
			StringTokenizer toke = new StringTokenizer( s );

			while ( toke.hasMoreElements() ) {
				inty[idx++] = Integer.parseInt( toke.nextToken() );
			}
		}
	}

	public void test2( int n ) {
		long start = System.currentTimeMillis();
		int[] intAr = new int[ 10 ];

		for ( int i = 0; i < n; ++i ) {
			integerize2( intAr );
		}

		long end = System.currentTimeMillis();
		System.out.println( end - start );
	}

	public void test( int n ) {
		long start = System.currentTimeMillis();

		int[] inty = new int[ 10 ];
		StringBuilder buffer = new StringBuilder( 32 );
		for ( int i = 0; i < n; ++i ) {
			for ( String s : TEST ) {
				integerize( s, inty, buffer );
			}
		}

		long end = System.currentTimeMillis();
		System.out.println( end - start );
	}

	public static void main( String[] args ) {
		new Integerizer().test( 1000000 );
		new Integerizer().test2( 1000000 );
	}

}
