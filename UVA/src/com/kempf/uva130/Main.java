package com.kempf.uva130;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() {
		while ( true ) {
			int[] nk = readInts( 2 );

			if ( nk[0] == 0 && nk[1] == 0 ) {
				break;
			}

			solve( nk[0], nk[1] );
		}
	}

	private void solve( int n, int k ) {
		for ( int i = 0; i < n; ++i ) {
			List<CircleOfDeath> circle = loadCircle( n );

			int idx = i;
			while ( circle.size() > 0 ) {
				for ( int kIdx = 0; kIdx < k - 1; ++kIdx ) {
					++idx;
				}

				CircleOfDeath killed = circle.get( idx % circle.size() );
				if ( killed.id == 1 ) {
					break;
				}

				++idx;
				for ( int kIdx = 0; kIdx < k - 1; ++kIdx ) {
					++idx;

					if ( circle.get( idx % circle.size() ).equals( killed ) ) {
						++idx;
					}
				}

				CircleOfDeath buryer = circle.get( idx % circle.size() );
				killed.id = buryer.id;
				circle.remove( buryer );
				idx = circle.indexOf( killed );
				++idx;
			}

			if ( circle.size() == 1 && circle.get( 0 ).id == 1 ) {
				System.out.println( i + 1 );
				return;
			}
		}
	}

	private List<CircleOfDeath> loadCircle( int n ) {
		List<CircleOfDeath> circle = new ArrayList<CircleOfDeath>();

		for ( int i = 0; i < n; ++i ) {
			circle.add( new CircleOfDeath( i + 1 ) );
		}

		return circle;
	}

	private static class CircleOfDeath {
		private int id;

		public CircleOfDeath( int id ) {
			this.id = id;
		}

	}

	protected int[] readInts( int num ) {
		int[] ints = new int[ num ];

		String input = Main.readln( 1024 );
		StringTokenizer data = new StringTokenizer( input );
		for ( int i = 0; i < ints.length; ++i ) {
			ints[i] = Integer.parseInt( data.nextToken() );
		}

		return ints;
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
