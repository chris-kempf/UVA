package com.kempf.uva164;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		System.out.println( levenshteinDistance( "abcde".toCharArray(), "bcgfe".toCharArray() ) );
		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

		}
	}

	private int levenshteinDistance( char[] s, char[] t ) {
		int m = s.length;
		int n = t.length;
		// for all i and j, d[i,j] will hold the Levenshtein distance between
		// the first i characters of s and the first j characters of t;
		// note that d has (m+1)*(n+1) values
		int[][] dist = new int[ m + 1 ][ n + 1 ];

		// source prefixes can be transformed into empty string by
		// dropping all characters
		for ( int i = 1; i < dist.length; ++i ) {
			dist[i][0] = i;
		}

		// target prefixes can be reached from empty source prefix
		// by inserting every character
		for ( int j = 1; j < dist[0].length; ++j ) {
			dist[0][j] = j;
		}

		for ( int j = 1; j <= n; ++j ) {
			for ( int i = 1; i <= m; ++i ) {
				if ( s[i - 1] == t[j - 1] ) {
					dist[i][j] = dist[i - 1][j - 1];
				} else {
					dist[i][j] = Math.min( dist[i - 1][j] + 1, Math.min( dist[i][j - 1] + 1, dist[i - 1][j - 1] + 1 ) );
				}
			}
		}

		debug( dist, s, t );
		return dist[m][n];
	}

	private void debug( int[][] dist, char[] s, char[] t ) {
		System.out.print( "   " );
		for ( int i = 0; i < t.length; ++i ) {
			System.out.print( t[i] + "  " );
		}
		System.out.println();

		for ( int i = 0; i < dist.length; ++i ) {
			if ( i > 0 ) {
				System.out.print( s[i - 1] + " " );
			} else {
				System.out.print( "   " );
			}
			
			for ( int j = 0; j < dist[0].length; ++j ) {
				System.out.print( dist[i][j] + " " );
			}

			System.out.println();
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
