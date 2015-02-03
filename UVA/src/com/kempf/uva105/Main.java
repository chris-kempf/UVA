package com.kempf.uva105;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		List<Integer> xs = new ArrayList<Integer>();
		int[] heights = new int[ 100002 ];

		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().isEmpty() ) {
				getSkyline( heights, xs );
				return;
			}

			StringTokenizer data = new StringTokenizer( input );

			Tower tower = new Tower( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			for ( int x = tower.L; x < tower.R; ++x ) {
				if ( heights[x] < tower.H ) {
					heights[x] = tower.H;
				}
			}

			xs.add( tower.L );
			xs.add( tower.R );
		}
	}

	private void getSkyline( int[] heights, List<Integer> xCords ) {
		Collections.sort( xCords );
		StringBuilder buffer = new StringBuilder( 256 );
		int height = 0;

		for ( int x = xCords.get( 0 ), limit = xCords.get( xCords.size() - 1 ); x <= limit; ++x ) {
			if ( heights[x] != height ) {
				buffer.append( x ).append( ' ' );
				buffer.append( heights[x] ).append( ' ' );
				height = heights[x];
			}
		}

		System.out.println( buffer.toString().trim() );
	}

	private static class Tower {
		private int L;
		private int H;
		private int R;

		public Tower( int l, int h, int r ) {
			L = l;
			H = h;
			R = r;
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
