package com.kempf.uva570;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import com.kempf.uva570.Main.Play;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		Play[] pos = new Play[] { Play.H, Play.K, Play.E, Play.B, Play.D };

		for ( int i = 0; i < 25; ++i ) {
			if ( i > 0 && i % 2 == 0 ) {
				System.out.println( 'R' );
			}
			int P = randy.nextInt( 8 ) + 5;
			String[] players = players( P, randy );

			System.out.println( "C " + P );
			for ( int j = 0; j < P; ++j ) {
				System.out.println( players[j] );
			}

			for ( int j = 0; j < 75; ++j ) {
				System.out.println( pos[randy.nextInt( 5 )] + " " + players[randy.nextInt( P )] );
			}
		}
		
		System.out.println( 'R' );
	}

	private static String[] players( int N, Random randy ) {
		String[] ps = new String[ N ];
		Set<String> seen = new HashSet<String>();

		for ( int i = 0; i < N; ++i ) {
			String p = player( randy );

			if ( seen.contains( p ) ) {
				--i;
			} else {
				seen.add( p );
				ps[i] = p;
			}
		}

		return ps;
	}

	private static String player( Random random ) {
		return "" + random.nextInt( 6 ) + random.nextInt( 6 );
	}

}
