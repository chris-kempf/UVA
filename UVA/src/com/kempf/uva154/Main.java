package com.kempf.uva154;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		List<City> cities = new ArrayList<City>();

		int idx = 1;
		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			if ( input.trim().startsWith( "e" ) ) {
				score( cities );
				cities.clear();
				idx = 1;
			} else {
				data = new StringTokenizer( input );
				String[] bins = data.nextToken().split( "," );
				City city = new City( idx++ );

				for ( String bin : bins ) {
					Bin b = Bin.valueOf( bin.substring( 0, 1 ) );

					switch ( bin.charAt( 2 ) ) {
						case 'S' :
							city.steel = b;
							break;
						case 'P' :
							city.plastic = b;
							break;
						case 'A' :
							city.aluminum = b;
							break;
						case 'G' :
							city.glass = b;
							break;
						case 'N' :
							city.newspaper = b;
							break;
					}

					cities.add( city );
				}
			}
		}
	}

	private void score( List<City> cities ) {
		for ( int i = 0; i < cities.size(); ++i ) {
			City cityToScore = cities.get( i );

			for ( int j = 0; j < cities.size(); ++j ) {
				if ( i != j ) {
					cityToScore.score( cities.get( j ) );
				}
			}
		}

		Collections.sort( cities );
		System.out.println( cities.get( 0 ).idx );
	}

	private static class City implements Comparable<City> {
		private int idx;
		private Bin plastic;
		private Bin glass;
		private Bin aluminum;
		private Bin steel;
		private Bin newspaper;
		private int score;

		public City( int idx ) {
			this.idx = idx;
		}

		public void score( City other ) {
			if ( plastic != other.plastic ) {
				++score;
			}

			if ( glass != other.glass ) {
				++score;
			}

			if ( aluminum != other.aluminum ) {
				++score;
			}

			if ( steel != other.steel ) {
				++score;
			}

			if ( newspaper != other.newspaper ) {
				++score;
			}
		}

		@Override
		public int compareTo( City o ) {
			return score - o.score;
		}

	}

	private static enum Bin {
		r, o, y, g, b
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
